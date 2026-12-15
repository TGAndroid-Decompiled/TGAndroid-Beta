package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class wv2 implements OnSuccessListener, OnFailureListener, qhb {
    public final int a;
    public final long b;
    public final int c;
    public final Object d;

    public wv2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    @Override
    public final void a(phb phbVar, boolean z) {
        String str;
        String str2;
        xhb xhbVar = (xhb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        lp3 lp3Var = null;
        if (!z && phbVar != null && phbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                lp3Var = DictationAsr.t(phbVar.a, strArr, zArr);
            } catch (Throwable th) {
                cg4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder l = ss9.l(i, "Dictation: captions: chunk ", " heard in ");
            l.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            l.append(" ms (decoded in ");
            l.append(elapsedRealtime - this.b);
            l.append(" ms): ");
            if (lp3Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(lp3Var);
                if (zArr[0]) {
                    str2 = "";
                } else {
                    str2 = ", unsure";
                }
                sb.append(str2);
                str = sb.toString();
            } else {
                str = strArr[0];
                if (str == null) {
                    str = "no verdict";
                }
            }
            ss9.r(str, l);
        }
        bm.f3(new rl7(xhbVar, i, z, this.c, lp3Var, zArr, phbVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public wv2(xhb xhbVar, int i, long j, int i2) {
        this.d = xhbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
