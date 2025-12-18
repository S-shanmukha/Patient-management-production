package com.billing.billig.grpc;

import com.billig.billing.BillingServiceGrpc.BillingServiceImplBase;
import com.billig.billing.BillRequest;
import com.billig.billing.BillResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@GrpcService
public class BillingGrpcService extends BillingServiceImplBase {

    @Override
    public void getBill(BillRequest request, StreamObserver<BillResponse> responseObserver) {
        // Implementation of the gRPC method
        log.info("Received billing request for account: " + request.getName());

        BillResponse response = BillResponse.newBuilder()
                .setAccountId("12345")
                .setStatus("Active")
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
    
}
