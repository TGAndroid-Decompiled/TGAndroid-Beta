package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ydc extends mdc {
    public String address;
    public k3c geo;
    public String provider;
    public String title;
    public String venue_id;
    public String venue_type;

    @Override
    public final String getName() {
        return "mediaAreaVenue";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = k3c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.title = inputSerializedData.readString(z);
        this.address = inputSerializedData.readString(z);
        this.provider = inputSerializedData.readString(z);
        this.venue_id = inputSerializedData.readString(z);
        this.venue_type = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1098720356);
        this.coordinates.serializeToStream(outputSerializedData);
        this.geo.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.venue_id);
        outputSerializedData.writeString(this.venue_type);
    }
}
