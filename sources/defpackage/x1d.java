package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class x1d extends TLObject {
    public static final int a = 0;
    public w1d category;
    public int count;
    public ArrayList<v1d> peers;

    @Override
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        w1d w1dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                w1dVar = w1d.topPeerCategoryForwardUsers;
                break;
            case -1419371685:
                w1dVar = w1d.topPeerCategoryBotsPM;
                break;
            case -1122524854:
                w1dVar = w1d.topPeerCategoryGroups;
                break;
            case -68239120:
                w1dVar = w1d.topPeerCategoryForwardChats;
                break;
            case -39945236:
                w1dVar = w1d.topPeerCategoryBotsApp;
                break;
            case 104314861:
                w1dVar = w1d.topPeerCategoryCorrespondents;
                break;
            case 344356834:
                w1dVar = w1d.topPeerCategoryBotsInline;
                break;
            case 371037736:
                w1dVar = w1d.topPeerCategoryChannels;
                break;
            case 511092620:
                w1dVar = w1d.topPeerCategoryPhoneCalls;
                break;
            case 1814361053:
                w1dVar = w1d.topPeerCategoryBotsGuestChat;
                break;
            default:
                w1dVar = null;
                break;
        }
        if (w1dVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = w1dVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new zgc((byte) 20), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
