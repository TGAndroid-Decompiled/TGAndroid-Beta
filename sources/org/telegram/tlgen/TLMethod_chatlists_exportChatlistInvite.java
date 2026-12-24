package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;
public class TLMethod_chatlists_exportChatlistInvite extends TLMethod<TL_chatlists.TL_chatlists_exportedChatlistInvite> {
    public TL_chatlists.TL_inputChatlistDialogFilter chatlist;
    public ArrayList<TLRPC.InputPeer> peers = new ArrayList<>();
    public String title;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2072885362);
        this.chatlist.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.peers);
    }

    @Override
    public TL_chatlists.TL_chatlists_exportedChatlistInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.TL_chatlists_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
