package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_chatlists;
public class TLMethod_chatlists_getChatlistUpdates extends TLMethod<TL_chatlists.TL_chatlists_chatlistUpdates> {
    public TL_chatlists.TL_inputChatlistDialogFilter chatlist;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1992190687);
        this.chatlist.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_chatlists.TL_chatlists_chatlistUpdates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.TL_chatlists_chatlistUpdates.TLdeserialize(inputSerializedData, i, z);
    }
}
