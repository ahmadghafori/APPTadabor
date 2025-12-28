package ir.app.tadabor.API.Service.Paymnet;

import ir.app.tadabor.API.UrlList.UrlService;

public enum URLPayment
{
    Payment("Payments/StartPayment");

    private final String roleName;
    URLPayment(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return UrlService.Server.toString()+UrlService.Payment.toString()+roleName;
    }
}
