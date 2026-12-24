package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_searchStickers extends TLMethod<TLRPC.messages_FoundStickers> {
    public boolean emojis;
    public String emoticon;
    private int flags;
    public long hash;
    public ArrayList<String> lang_code = new ArrayList<>();
    public int limit;
    public int offset;
    public String q;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(699516522);
        int flag = TLObject.setFlag(this.flags, 1, this.emojis);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeString(this.emoticon);
        Vector.serializeString(outputSerializedData, this.lang_code);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_FoundStickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_FoundStickers.TLdeserialize(inputSerializedData, i, z);
    }
}
