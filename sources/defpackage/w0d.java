package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w0d extends TLMethod {
    public boolean add_phone_privacy_exception;
    public String first_name;
    private int flags;
    public TLRPC.InputUser id;
    public String last_name;
    public TLRPC.TL_textWithEntities note;
    public String phone;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.addContact";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-642109868);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.add_phone_privacy_exception);
        this.flags = flag;
        if (this.note == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
        outputSerializedData.writeString(this.phone);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.note.serializeToStream(outputSerializedData);
        }
    }
}
