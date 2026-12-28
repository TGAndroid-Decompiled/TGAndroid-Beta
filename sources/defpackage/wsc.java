package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
public final class wsc extends TLObject {
    public static final int a = 0;
    public usc category;
    public int count;
    public ArrayList<tsc> peers;

    @Override
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        usc uscVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                uscVar = usc.topPeerCategoryForwardUsers;
                break;
            case -1419371685:
                uscVar = usc.topPeerCategoryBotsPM;
                break;
            case -1122524854:
                uscVar = usc.topPeerCategoryGroups;
                break;
            case -68239120:
                uscVar = usc.topPeerCategoryForwardChats;
                break;
            case -39945236:
                uscVar = usc.topPeerCategoryBotsApp;
                break;
            case 104314861:
                uscVar = usc.topPeerCategoryCorrespondents;
                break;
            case 344356834:
                uscVar = usc.topPeerCategoryBotsInline;
                break;
            case 371037736:
                uscVar = usc.topPeerCategoryChannels;
                break;
            case 511092620:
                uscVar = usc.topPeerCategoryPhoneCalls;
                break;
            case 1814361053:
                uscVar = usc.topPeerCategoryBotsGuestChat;
                break;
            default:
                uscVar = null;
                break;
        }
        if (uscVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = uscVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new vsc((byte) 0), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
