package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
public final class wx2 implements OnSuccessListener, OnFailureListener {
    public final int a;
    public final long b;
    public final int c;
    public final Object d;

    public wx2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = str;
    }

    public final void a(crb crbVar, boolean z) {
        String str;
        String str2;
        jrb jrbVar = (jrb) this.d;
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int i = this.a;
        t63 t63Var = null;
        if (!z && crbVar != null && crbVar.a != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                t63Var = DictationAsr.C(crbVar.a, strArr, zArr);
            } catch (Throwable th) {
                mk4.e("Dictation: captions: can't hear the video", th);
            }
            StringBuilder l = ayb.l(i, "Dictation: captions: chunk ", " heard in ");
            l.append(SystemClock.elapsedRealtime() - elapsedRealtime);
            l.append(" ms (decoded in ");
            l.append(elapsedRealtime - this.b);
            l.append(" ms): ");
            if (t63Var != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(t63Var);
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
            de9.r(str, l);
        }
        an.h3(new os7(jrbVar, i, z, this.c, t63Var, zArr, crbVar, strArr));
    }

    @Override
    public final void onFailure(Exception exc) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$23(this.a, this.b, this.c, (String) this.d, exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ConnectionsManager.lambda$onIntegrityCheckClassic$22(this.a, this.b, this.c, (String) this.d, (IntegrityTokenResponse) obj);
    }

    public wx2(jrb jrbVar, int i, long j, int i2) {
        this.d = jrbVar;
        this.a = i;
        this.b = j;
        this.c = i2;
    }
}
