package com.patient_manage.demo.grpc;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.billig.billing.BillRequest;
import com.billig.billing.BillResponse;
import com.billig.billing.BillingServiceGrpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

@Service
@lombok.extern.slf4j.Slf4j
public class BillingServiceGrpcClient {
    private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;

    public BillingServiceGrpcClient(
            @Value("${billing.service.address:localhost}") String serverAddress,
            @Value("${billing.service.port:9090}") int serverPort
    ) {
        log.info("Connecting to Billing gRPC Service at {}:{}", serverAddress, serverPort);
        ManagedChannel channel = ManagedChannelBuilder.forAddress(serverAddress, serverPort)
                .usePlaintext()
                .build();
        blockingStub = BillingServiceGrpc.newBlockingStub(channel);
    }
      public BillResponse getBill(String patientId, String name, String email){
        log.info("Requesting bill for patientId: {}, name: {}, email: {}", patientId, name, email);
        BillRequest request = BillRequest.newBuilder()
                .setPatienti(patientId)
                .setName(name)
                .setEmail(email)
                .build();
            BillResponse response = blockingStub.getBill(request);
            log.info("Received bill response: {}", response);
            return response;
      }
    }
