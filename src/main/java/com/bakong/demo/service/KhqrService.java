package com.bakong.demo.service;
import org.springframework.stereotype.Service;

import kh.gov.nbc.bakong_khqr.BakongKHQR;
import kh.gov.nbc.bakong_khqr.model.KHQRCurrency;
import kh.gov.nbc.bakong_khqr.model.KHQRData;
import kh.gov.nbc.bakong_khqr.model.KHQRResponse;
import kh.gov.nbc.bakong_khqr.model.MerchantInfo;

@Service
public class KhqrService {
	public String generateMerchantQr(Double amount, String billNumber) {
        MerchantInfo merchantInfo = new MerchantInfo();
        merchantInfo.setBakongAccountId("your_account@bank");
        merchantInfo.setMerchantName("Your Store Name");
        merchantInfo.setAmount(amount);
        merchantInfo.setCurrency(KHQRCurrency.USD);
        merchantInfo.setBillNumber(billNumber);
        
        // Generate the KHQR string
        KHQRResponse<KHQRData> response = BakongKHQR.generateMerchant(merchantInfo);
        
        if (response.getKHQRStatus().getErrorCode() == null) {
            return response.getData().getQr(); // Returns the EMVCo QR string
        }
        return null;
    }
}
