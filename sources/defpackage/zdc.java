package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class zdc extends x9c {
    public d7c key;
    public ArrayList<TLRPC.PrivacyRule> rules;

    @Override
    public final String getName() {
        return "updatePrivacy";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        d7c d7cVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                d7cVar = d7c.privacyKeyProfilePhoto;
                break;
            case -1534675103:
                d7cVar = d7c.privacyKeyAbout;
                break;
            case -1137792208:
                d7cVar = d7c.privacyKeyStatusTimestamp;
                break;
            case -778378131:
                d7cVar = d7c.privacyKeyPhoneNumber;
                break;
            case -8759525:
                d7cVar = d7c.privacyKeySavedMusic;
                break;
            case 110621716:
                d7cVar = d7c.privacyKeyVoiceMessages;
                break;
            case 399722706:
                d7cVar = d7c.privacyKeyNoPaidMessages;
                break;
            case 536913176:
                d7cVar = d7c.privacyKeyBirthday;
                break;
            case 749010424:
                d7cVar = d7c.privacyKeyStarGiftsAutoSave;
                break;
            case 961092808:
                d7cVar = d7c.privacyKeyPhoneP2P;
                break;
            case 1030105979:
                d7cVar = d7c.privacyKeyPhoneCall;
                break;
            case 1124062251:
                d7cVar = d7c.privacyKeyAddedByPhone;
                break;
            case 1343122938:
                d7cVar = d7c.privacyKeyChatInvite;
                break;
            case 1777096355:
                d7cVar = d7c.privacyKeyForwards;
                break;
            default:
                d7cVar = null;
                break;
        }
        if (d7cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = d7cVar;
        this.rules = Vector.deserialize(inputSerializedData, new cld((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
