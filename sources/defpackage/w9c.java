package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class w9c extends TLObject {
    public static final int a = 0;
    public TLRPC.Document document;
    public ArrayList<String> languages = new ArrayList<>();
    public int version;

    @Override
    public final String getName() {
        return "transcriptionModel";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages = Vector.deserializeString(inputSerializedData, z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(12676885);
        this.document.serializeToStream(outputSerializedData);
        Vector.serializeString(outputSerializedData, this.languages);
        outputSerializedData.writeInt32(this.version);
    }
}
