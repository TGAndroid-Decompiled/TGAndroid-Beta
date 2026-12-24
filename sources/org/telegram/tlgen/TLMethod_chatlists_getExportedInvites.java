package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_chatlists;
public class TLMethod_chatlists_getExportedInvites extends TLMethod<TL_chatlists.TL_chatlists_exportedInvites> {
    public TL_chatlists.TL_inputChatlistDialogFilter chatlist;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-838608253);
        this.chatlist.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_chatlists.TL_chatlists_exportedInvites deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.TL_chatlists_exportedInvites.TLdeserialize(inputSerializedData, i, z);
    }
}
