package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class yfc extends x9c {
    public boolean delete;
    public TL_account.WebDomainException exception;
    public int flags;
    public boolean open_external_browser;

    @Override
    public final String getName() {
        return "updateWebBrowserException";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.delete = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.open_external_browser = inputSerializedData.readBool(z);
        }
        this.exception = TL_account.WebDomainException.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(335872721);
        int flag = TLObject.setFlag(this.flags, 2, this.delete);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.open_external_browser);
        }
        this.exception.serializeToStream(outputSerializedData);
    }
}
