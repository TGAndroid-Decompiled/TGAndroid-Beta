package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class z83 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final y83 j;

    public z83() {
        y83 y83Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            y83Var = new y83(cryptoInfo);
        } else {
            y83Var = null;
        }
        this.j = y83Var;
    }
}
