package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
public final class yh4 extends pha {
    public final byte m0;
    public final t99 n0;

    public yh4(zh4 zh4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = zh4Var;
    }

    @Override
    public final boolean d(s67 s67Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        ArrayList arrayList = null;
        t99 t99Var = this.n0;
        switch (b) {
            case 0:
                fi4 fi4Var = ((zh4) t99Var).w;
                if (!s67.Q4(s67Var.k) && !s67Var.g4()) {
                    if (!s67Var.I3()) {
                        return false;
                    }
                    String str = fi4Var.R;
                    long j = fi4Var.F;
                    long j2 = fi4Var.I;
                    mq6 mq6Var = new mq6(str, j, j2, j2, fi4Var.E);
                    mq6Var.g = fi4Var.O;
                    mq6Var.h = fi4Var.w;
                    mq6Var.f = fi4Var.P;
                    mq6Var.i = fi4Var.K;
                    return MediaController.z().q0(fi4Var.f, s67Var, 0L, true, mq6Var, 0L);
                }
                boolean V = MediaController.z().V(s67Var);
                MediaController z = MediaController.z();
                if (V) {
                    arrayList = fi4Var.f;
                }
                z.u0(arrayList, false);
                return V;
            case 1:
                wka wkaVar = (wka) t99Var;
                if (!s67.Q4(s67Var.k) && !s67Var.g4()) {
                    if (!s67Var.I3()) {
                        return false;
                    }
                    MediaController z2 = MediaController.z();
                    ArrayList arrayList2 = wkaVar.d;
                    zla zlaVar = wkaVar.w;
                    long j3 = zlaVar.f1;
                    playlistTopicId = zlaVar.getPlaylistTopicId();
                    return z2.q0(arrayList2, s67Var, j3, true, null, playlistTopicId);
                }
                boolean V2 = MediaController.z().V(s67Var);
                MediaController z3 = MediaController.z();
                if (V2) {
                    arrayList = wkaVar.d;
                }
                z3.u0(arrayList, false);
                if (s67Var.g4()) {
                    MediaController.z().m0(false);
                }
                return V2;
            default:
                mla mlaVar = (mla) t99Var;
                byte b2 = mlaVar.d;
                zla zlaVar2 = mlaVar.f;
                if (!s67.Q4(s67Var.k) && !s67Var.g4()) {
                    if (!s67Var.I3()) {
                        return false;
                    }
                    MediaController z4 = MediaController.z();
                    ArrayList arrayList3 = zlaVar2.w1[b2].a;
                    long j4 = zlaVar2.f1;
                    playlistTopicId2 = zlaVar2.getPlaylistTopicId();
                    return z4.q0(arrayList3, s67Var, j4, true, null, playlistTopicId2);
                }
                boolean V3 = MediaController.z().V(s67Var);
                MediaController z5 = MediaController.z();
                if (V3) {
                    arrayList = zlaVar2.w1[b2].a;
                }
                z5.u0(arrayList, false);
                return V3;
        }
    }

    public yh4(t99 t99Var, Context context, wqb wqbVar, byte b) {
        super(0, wqbVar, context);
        this.m0 = b;
        this.n0 = t99Var;
    }
}
