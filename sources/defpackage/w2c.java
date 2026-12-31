package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class w2c extends v2c {
    public final byte a;

    public w2c(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputMediaContact";
            case 1:
                return "inputMediaGeoLive";
            case 2:
                return "inputMediaGeoPoint";
            default:
                return "inputMediaVenue";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.phone_number = inputSerializedData.readString(z);
                this.first_name = inputSerializedData.readString(z);
                this.last_name = inputSerializedData.readString(z);
                this.vcard = inputSerializedData.readString(z);
                return;
            case 1:
                int readInt32 = inputSerializedData.readInt32(z);
                this.flags = readInt32;
                this.stopped = TLObject.hasFlag(readInt32, 1);
                this.geo_point = a2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.heading = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.period = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.proximity_notification_radius = inputSerializedData.readInt32(z);
                    return;
                }
                return;
            case 2:
                this.geo_point = a2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                return;
            default:
                this.geo_point = a2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.title = inputSerializedData.readString(z);
                this.address = inputSerializedData.readString(z);
                this.provider = inputSerializedData.readString(z);
                this.venue_id = inputSerializedData.readString(z);
                this.venue_type = inputSerializedData.readString(z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-122978821);
                outputSerializedData.writeString(this.phone_number);
                outputSerializedData.writeString(this.first_name);
                outputSerializedData.writeString(this.last_name);
                outputSerializedData.writeString(this.vcard);
                return;
            case 1:
                outputSerializedData.writeInt32(-1759532989);
                int flag = TLObject.setFlag(this.flags, 1, this.stopped);
                this.flags = flag;
                outputSerializedData.writeInt32(flag);
                this.geo_point.serializeToStream(outputSerializedData);
                if (TLObject.hasFlag(this.flags, 4)) {
                    outputSerializedData.writeInt32(this.heading);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    outputSerializedData.writeInt32(this.period);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    outputSerializedData.writeInt32(this.proximity_notification_radius);
                    return;
                }
                return;
            case 2:
                outputSerializedData.writeInt32(-104578748);
                this.geo_point.serializeToStream(outputSerializedData);
                return;
            default:
                outputSerializedData.writeInt32(-1052959727);
                this.geo_point.serializeToStream(outputSerializedData);
                outputSerializedData.writeString(this.title);
                outputSerializedData.writeString(this.address);
                outputSerializedData.writeString(this.provider);
                outputSerializedData.writeString(this.venue_id);
                outputSerializedData.writeString(this.venue_type);
                return;
        }
    }
}
