package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class wv2 implements OnSuccessListener, OnFailureListener, lhb {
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
    public final void a(khb khbVar, boolean z) {
        String str;
        shb shbVar = (shb) this.d;
        String[] strArr = new String[1];
        int i = this.a;
        lp3 lp3Var = 0;
        if (!z && khbVar != null && khbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                lp3Var = DictationAsr.t(khbVar.a, strArr);
            } catch (Throwable th) {
                bg4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder l = ps9.l(i, "Dictation: captions: chunk ", " heard in ");
            l.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            l.append(" ms (decoded in ");
            l.append(elapsedRealtime - this.b);
            l.append(" ms): ");
            if (lp3Var != null) {
                str = lp3Var;
            } else {
                str = strArr[0];
                if (str == null) {
                    str = "no verdict";
                }
            }
            l.append((Object) str);
            bg4.b(l.toString());
        }
        bm.f3(new jg7(shbVar, i, z, this.c, lp3Var, khbVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$26(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$25(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public wv2(shb shbVar, int i, long j, int i2) {
        this.d = shbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
