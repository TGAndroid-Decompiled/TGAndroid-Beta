package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yac implements to3 {
    public final Integer a;
    public final ca7 b;
    public final int c;
    public final long d;
    public final long e;

    public yac(Integer num, ca7 ca7Var, int i, long j, long j2) {
        this.a = num;
        this.b = ca7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = abc.U;
            Integer num = this.a;
            hashMap.remove(num);
            abc.T.remove(num);
        }
        ca7 ca7Var = this.b;
        if (str == null) {
            abc.r(ca7Var);
            return;
        }
        TLRPC.Message message = ca7Var.k;
        if (!z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            message.voiceTranscription = str;
            message.voiceTranscriptionWords = iArr;
            message.voiceTranscriptionLocal = true;
            message.voiceTranscriptionFinal = false;
            message.voiceTranscriptionOpen = true;
            abc.u(ca7Var);
            ru7.f(this.c).k(ru7.C1, ca7Var, null, null, Boolean.TRUE, Boolean.FALSE);
            return;
        }
        am.g3(new af(ca7Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
    }

    public final void b(boolean z, String str, long j, long j2) {
        rd1 rd1Var;
        ca7 ca7Var = this.b;
        Integer valueOf = Integer.valueOf(abc.v(ca7Var));
        if (!z) {
            abc.q(valueOf);
        } else if (abc.T.containsKey(valueOf)) {
            abc.V.put(valueOf, ca7Var);
            rd1 rd1Var2 = abc.W;
            if (rd1Var2 == null) {
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    rd1 rd1Var3 = new rd1(S, str, new fta((byte) 12));
                    abc.W = rd1Var3;
                    rd1Var = rd1Var3;
                } else {
                    return;
                }
            } else {
                rd1Var = rd1Var2;
            }
            rd1Var.h(j, j2, true);
        }
    }
}
