package defpackage;

import android.media.MediaCodec;
import android.os.Build;
public final class w63 {
    public byte[] a;
    public byte[] b;
    public byte c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public final MediaCodec.CryptoInfo i;
    public final v63 j;

    public w63() {
        v63 v63Var;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        if (Build.VERSION.SDK_INT >= 24) {
            v63Var = new v63(cryptoInfo);
        } else {
            v63Var = null;
        }
        this.j = v63Var;
    }
}
