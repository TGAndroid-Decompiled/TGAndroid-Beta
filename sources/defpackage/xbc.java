package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class xbc extends gac {
    public String comment;
    public boolean comment_encrypted;
    public boolean comment_encrypted_preparing;
    public String onramp_provider_name;
    public String peer_address;
    public String transaction_id;

    @Override
    public final String getName() {
        return "messageActionGramTransfer";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.comment_encrypted = TLObject.hasFlag(readInt32, 2);
        this.amount = inputSerializedData.readInt64(z);
        this.peer_address = inputSerializedData.readString(z);
        this.transaction_id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.comment = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.onramp_provider_name = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(888697961);
        int flag = TLObject.setFlag(this.flags, 2, this.comment_encrypted);
        this.flags = flag;
        boolean z2 = false;
        if (this.comment != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.onramp_provider_name != null) {
            z2 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeString(this.peer_address);
        outputSerializedData.writeString(this.transaction_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.comment);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.onramp_provider_name);
        }
    }
}
