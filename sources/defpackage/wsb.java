package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class wsb extends TLObject {
    public int dc_id;
    public int flags;
    public boolean has_video;
    public TLRPC.FileLocation photo_big;
    public long photo_id;
    public TLRPC.FileLocation photo_small;
    public BitmapDrawable strippedBitmap;
    public byte[] stripped_thumb;

    public static wsb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_chatPhoto_layer126;
        switch (i) {
            case -770990276:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer126();
                break;
            case 476978193:
                tL_chatPhoto_layer126 = new TLObject();
                break;
            case 935395612:
                tL_chatPhoto_layer126 = new TLObject();
                break;
            case 1197267925:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer115();
                break;
            case 1200680453:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer127();
                break;
            case 1632839530:
                tL_chatPhoto_layer126 = new TLRPC.TL_chatPhoto_layer97();
                break;
            default:
                tL_chatPhoto_layer126 = null;
                break;
        }
        return (wsb) TLObject.TLdeserialize("ChatPhoto", tL_chatPhoto_layer126, inputSerializedData, i, z);
    }
}
