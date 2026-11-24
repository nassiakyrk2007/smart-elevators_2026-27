package gr.aueb.dmst.dds.evaluation;

public class VirtualRequest {

    private int originFloor;
    private int destinationFloor;

public VirtualRequest(int originFloor, int destinationFloor) {

    if (originFloor == destinationFloor) {
        throw new IllegalArgumentException(
            "Origin and destination floors must be different."
        );
    }

    this.originFloor = originFloor;
    this.destinationFloor = destinationFloor;
}

public int getOriginFloor() {
    return originFloor;
}

public int getDestinationFloor() {
    return destinationFloor;
}
}
