package pn.bank.bank_ui_service.controller;

import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import pn.bank.bank_account_entity.data.ClientEntity;
import pn.bank.bank_account_entity.messages.InfoMessages;
import pn.bank.bank_ui_service.data.AccountInfoDTO;
import pn.bank.bank_ui_service.data.CashActionType;
import pn.bank.bank_ui_service.data.ClientData;
import pn.bank.bank_ui_service.services.AccountService;
import pn.bank.bank_ui_service.services.FullDataConverterService;
import pn.bank.bank_ui_service.services.LoginService;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Контроллер main.html.
 * <p>
 * Используемая модель для main.html:
 * model.addAttribute("name", name);
 * model.addAttribute("birthdate", birthdate.format(DateTimeFormatter.ISO_DATE));
 * model.addAttribute("sum", sum);
 * model.addAttribute("accounts", accounts);
 * model.addAttribute("errors", errors);
 * model.addAttribute("info", info);
 * <p>
 * Поля модели:
 * name - Фамилия Имя текущего пользователя, String (обязательное)
 * birthdate - дата рождения текущего пользователя, String в формате 'YYYY-MM-DD' (обязательное)
 * sum - сумма на счету текущего пользователя, Integer (обязательное)
 * accounts - список аккаунтов, которым можно перевести деньги, List<AccountDto> (обязательное)
 * errors - список ошибок после выполнения действий, List<String> (не обязательное)
 * info - строка успешности после выполнения действия, String (не обязательное)
 * <p>
 * С примерами использования можно ознакомиться в тестовом классе заглушке AccountStub
 */
@Slf4j
@Controller
public class MainController {


    @Autowired
    private LoginService loginService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private FullDataConverterService dataConverterService;

    /**
     * GET /.
     * Редирект на GET /account
     */
    @GetMapping
    public String index() {
        return "redirect:/account";
    }

    /**
     * GET /account.
     * Что нужно сделать:
     * 1. Сходить в сервис accounts через Gateway API для получения данных аккаунта по REST
     * 2. Заполнить модель main.html полученными из ответа данными
     * 3. Текущего пользователя можно получить из контекста Security
     */
    @GetMapping("/account")
    public String getAccount(Model model) throws Exception {
        // TODO: Заменить на то, что описано в комментарии к методу
        fillModel(model, null, null);

        return "main";
    }

    @GetMapping("/norm")
    public String getAccountNorm(Model model) throws Exception {
        // TODO: Заменить на то, что описано в комментарии к методу
        fillModel(model, null, null);
        model.addAttribute("info", InfoMessages.TRANSFER_INFO);

        return "main";
    }

    @GetMapping("/err-transfer")
    public String getAccountError(Model model) throws Exception {
        fillModel(model, null, null);
        model.addAttribute("errors", InfoMessages.TRANSFER_ERROR);
        return "main";
    }

    /**
     * POST /account.
     * Что нужно сделать:
     * 1. Сходить в сервис accounts через Gateway API для изменения данных текущего пользователя по REST
     * 2. Заполнить модель main.html полученными из ответа данными
     * 3. Текущего пользователя можно получить из контекста Security
     * <p>
     * Изменяемые данные:
     * 1. name - Фамилия Имя
     * 2. birthdate - дата рождения в формате YYYY-DD-MM
     */
    @PostMapping("/account")
    public String editAccount(
            Model model,
            @RequestParam("name") String name
    ) throws Exception {
        // TODO: Заменить на то, что описано в комментарии к методу
        fillModel(model, null, null);

        return "main";
    }

    /**
     * POST /cash.
     * Что нужно сделать:
     * 1. Сходить в сервис cash через Gateway API для снятия/пополнения счета текущего аккаунта по REST
     * 2. Заполнить модель main.html полученными из ответа данными
     * 3. Текущего пользователя можно получить из контекста Security
     * <p>
     * Параметры:
     * 1. value - сумма списания
     * 2. action - GET (снять), PUT (пополнить)
     */
    @PostMapping("/cash")
    public String editCash(
            Model model,
            @RequestParam("value") double value,
            @RequestParam("idv") long id,
            @RequestParam("action") CashActionType action

    ) throws IOException, InterruptedException {
        // TODO: Заменить на то, что описано в комментарии к методу
        accountService.editCash(id, value, action);

        return "redirect:/account";
    }

    /**
     * POST /transfer.
     * Что нужно сделать:
     * 1. Сходить в сервис accounts через Gateway API для перевода со счета текущего аккаунта на счет другого аккаунта по REST
     * 2. Заполнить модель main.html полученными из ответа данными
     * 3. Текущего пользователя можно получить из контекста Security
     * <p>
     * Параметры:
     * 1. value - сумма списания
     * 2. login - логин пользователя получателя
     */
    @PostMapping("/transfer")
    public String transfer(
            Model model,
            @RequestParam("value") int value,
            @RequestParam("to") long to,
            @RequestParam("from") long from
    ) throws IOException, InterruptedException {
        // TODO: Заменить на то, что описано в комментарии к методу
        if (accountService.transfer(value, from, to) == null) {
            log.error(InfoMessages.TRANSFER_ERROR);
            return "redirect:/err-transfer";
        }
        log.error(InfoMessages.TRANSFER_INFO);
        return "redirect:/norm";
    }


    private void fillModel(Model model, @Nullable List<String> errors, @Nullable String info) throws Exception {
        ClientEntity client=loginService.getClient();
if(client==null) return;

  String login = client.getLogin();
        System.out.println("FILL "+login);
        ClientData clientData = dataConverterService.getClientDataByLogin(login);
        dataConverterService.addAccountData(clientData);
        model.addAttribute("name", clientData.getLogin());

        if (!clientData.getAccountDataList().isEmpty()) {
            Set<ClientData> singleClientData = new HashSet<>();
            singleClientData.add(clientData);
            Set<AccountInfoDTO> myACC = new HashSet<>();
                    //dataConverterService.accInfoData(singleClientData);
            Double summ = 0d;
            for (AccountInfoDTO adto : myACC) {
                summ += adto.getSum();
            }
            model.addAttribute("myaccount", myACC);
            // clientData.getAccountDataList()
            // );


            model.addAttribute("num",22);
            model.addAttribute("num", clientData.getAccountDataList().get(0).getId());
            model.addAttribute("sum", summ);
            Set<ClientData> fullAccountList =
                    dataConverterService.getClientData();

            model.addAttribute("accounts",
                    dataConverterService.accInfoData(fullAccountList));
        }
        model.addAttribute("errors", null);
        //     model.addAttribute("info", "info");

        /*
        AccountInfoDTO adto = accountService.getAccountInfoDTOFixed();
        model.addAttribute("name", adto.getFio());
        model.addAttribute("num", adto.getNum());
        model.addAttribute("sum", adto.getSum());
        model.addAttribute("accounts", accountService.getAccountInfoDTOList());
        model.addAttribute("errors", null);
        model.addAttribute("info", "info");

         */
    }
}
