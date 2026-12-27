package sn.diag.bullingservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.diag.bullingservice.dao.BillRepository;
import sn.diag.bullingservice.dao.ProductIteamRepository;
import sn.diag.bullingservice.entity.Customer;
import sn.diag.bullingservice.feign.CustomerRestClient;
import sn.diag.bullingservice.feign.ProductRestClient;
import sn.diag.bullingservice.model.Bill;
import sn.diag.bullingservice.model.ProductIteam;

import java.util.List;

@RestController
public class BillController {

    private final BillRepository billRepository;
    private final ProductIteamRepository productIteamRepository;
    private final CustomerRestClient customerRestClient;
    private final ProductRestClient productRestClient;

    public BillController(BillRepository billRepository, ProductIteamRepository productIteamRepository, CustomerRestClient customerRestClient, ProductRestClient productRestClient) {
        this.billRepository = billRepository;
        this.productIteamRepository = productIteamRepository;
        this.customerRestClient = customerRestClient;
        this.productRestClient = productRestClient;
    }
    @GetMapping(path = "/bills")
    public List<Bill> getAllBill(){
        return billRepository.findAll();

    }
    @GetMapping(path = "/bills/{id}")
    public Bill getBillById(@PathVariable Long id){
        Bill bill = billRepository.findById(id).get();
        return bill;
    }
}
