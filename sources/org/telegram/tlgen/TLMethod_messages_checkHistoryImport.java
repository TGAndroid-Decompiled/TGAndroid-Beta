package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_checkHistoryImport extends TLMethod<TLRPC.TL_messages_historyImportParsed> {
    public String import_head;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1140726259);
        outputSerializedData.writeString(this.import_head);
    }

    @Override
    public TLRPC.TL_messages_historyImportParsed deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_historyImportParsed.TLdeserialize(inputSerializedData, i, z);
    }
}
