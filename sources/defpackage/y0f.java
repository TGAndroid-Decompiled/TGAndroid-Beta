package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y0f implements xp3 {
    public final Integer a;
    public final dc7 b;
    public final int c;
    public final long d;
    public final long e;

    public y0f(Integer num, dc7 dc7Var, int i, long j, long j2) {
        this.a = num;
        this.b = dc7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = a1f.V;
            Integer num = this.a;
            hashMap.remove(num);
            a1f.U.remove(num);
        }
        dc7 dc7Var = this.b;
        if (str == null) {
            a1f.r(dc7Var);
            return;
        }
        TLRPC.Message message = dc7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            a1f.u(dc7Var);
            ex7.f(this.c).k(ex7.C1, dc7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        nm.i3(new tf(dc7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        xd1 xd1Var;
        dc7 dc7Var = this.b;
        Integer valueOf = Integer.valueOf(a1f.v(dc7Var));
        if (!z) {
            a1f.q(valueOf);
        } else if (a1f.U.containsKey(valueOf)) {
            a1f.W.put(valueOf, dc7Var);
            xd1 xd1Var2 = a1f.X;
            if (xd1Var2 == null) {
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    xd1 xd1Var3 = new xd1(T, str, new uua((byte) 13));
                    a1f.X = xd1Var3;
                    xd1Var = xd1Var3;
                } else {
                    return;
                }
            } else {
                xd1Var = xd1Var2;
            }
            xd1Var.f(j, j2, true);
        }
    }
}
