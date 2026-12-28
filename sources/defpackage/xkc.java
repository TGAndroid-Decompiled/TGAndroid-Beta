package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
public enum xkc implements TLEnum {
    profileTabFiles(-1422681088),
    profileTabGifs(-1564412267),
    profileTabGifts(1296815210),
    profileTabLinks(-748329831),
    profileTabMedia(1925597525),
    profileTabMusic(-1624780178),
    profileTabPosts(-1181952362),
    profileTabVoice(-461960914);
    
    private final int constructor;

    xkc(int i) {
        this.constructor = i;
    }

    public static xkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        xkc xkcVar;
        switch (i) {
            case -1624780178:
                xkcVar = profileTabMusic;
                break;
            case -1564412267:
                xkcVar = profileTabGifs;
                break;
            case -1422681088:
                xkcVar = profileTabFiles;
                break;
            case -1181952362:
                xkcVar = profileTabPosts;
                break;
            case -748329831:
                xkcVar = profileTabLinks;
                break;
            case -461960914:
                xkcVar = profileTabVoice;
                break;
            case 1296815210:
                xkcVar = profileTabGifts;
                break;
            case 1925597525:
                xkcVar = profileTabMedia;
                break;
            default:
                xkcVar = null;
                break;
        }
        if (xkcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return xkcVar;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
