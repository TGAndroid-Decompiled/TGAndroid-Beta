package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xi2 implements s83, me2, mx9, na4, oa4, OnFailureListener {
    public final byte a;
    public long b;
    public Object c;

    public xi2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                return;
            case 3:
            default:
                this.b = 0L;
                return;
            case 4:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                return;
        }
    }

    @Override
    public final void A() {
        ((oa4) this.c).A();
    }

    public final void B() {
        this.b = 0L;
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var != null) {
            xi2Var.B();
        }
    }

    public final void C(int i) {
        if (i >= 64) {
            s();
            ((xi2) this.c).C(i - 64);
            return;
        }
        this.b |= 1 << i;
    }

    @Override
    public final long I(long j, long j2) {
        return wkc.f(((qj2) this.c).e, j + this.b, true);
    }

    @Override
    public final boolean R() {
        return true;
    }

    @Override
    public final long U() {
        return 0L;
    }

    @Override
    public final long X(long j) {
        return ((qj2) this.c).a;
    }

    @Override
    public final long Z(long j, long j2) {
        return ((qj2) this.c).a;
    }

    public final void a(int i) {
        if (i >= 64) {
            xi2 xi2Var = (xi2) this.c;
            if (xi2Var != null) {
                xi2Var.a(i - 64);
                return;
            }
            return;
        }
        this.b &= ~(1 << i);
    }

    @Override
    public final void b(int i, int i2, byte[] bArr) {
        ((md3) this.c).d(bArr, i, i2, false);
    }

    @Override
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((md3) this.c).c(bArr, 0, i2, z);
    }

    @Override
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((md3) this.c).d(bArr, i, i2, z);
    }

    @Override
    public final long e(long j) {
        return ((qj2) this.c).e[(int) j] - this.b;
    }

    @Override
    public final long f() {
        return ((md3) this.c).f() - this.b;
    }

    @Override
    public final void g(int i) {
        ((md3) this.c).a(i, false);
    }

    @Override
    public final long getLength() {
        return ((md3) this.c).c - this.b;
    }

    @Override
    public final long getPosition() {
        return ((md3) this.c).d - this.b;
    }

    @Override
    public final void h() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ?? eVar = new e(bundle);
        eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        eVar.e = profileActivity.n5;
        profileActivity.presentFragment((e) eVar);
    }

    @Override
    public final void i() {
        ((md3) this.c).f = 0;
    }

    @Override
    public final long j(long j, long j2) {
        return ((qj2) this.c).d[(int) j];
    }

    @Override
    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((zv9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override
    public final void l() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            m41.A(profileActivity, z, null).j();
        }
        profileActivity.Z3();
        profileActivity.l4(true);
    }

    @Override
    public final void m(int i) {
        ((md3) this.c).l(i, false);
    }

    @Override
    public final jac m0(int i, int i2) {
        return ((oa4) this.c).m0(i, i2);
    }

    @Override
    public final void n() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = j07.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new k39(k, profileActivity.A0));
        }
    }

    @Override
    public final void o(MediaFormat mediaFormat) {
        ((zv9) this.c).n(mediaFormat, true);
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        switch (this.a) {
            case 9:
                if (exc instanceof ap) {
                    i = ((ap) exc).getStatusCode();
                } else {
                    i = 13;
                }
                long j = this.b;
                for (tnd tndVar : ((yh9) ((kv9) this.c).d).c.d) {
                    tndVar.b(j, i, null);
                }
                return;
            case 10:
                ((wbf) this.c).b.set(this.b);
                return;
            case 11:
                ((wbf) this.c).b.set(this.b);
                return;
            default:
                ((AtomicLong) ((vec) this.c).c).set(this.b);
                return;
        }
    }

    @Override
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        SharedPreferences sharedPreferences = xi7.s1(ProfileActivity.Z0(profileActivity)).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(cx7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + cx7.p(j, profileActivity.g1, false), z2).apply();
        if (m41.a(profileActivity)) {
            m41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    public final int q(int i) {
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var == null) {
            long j = this.b;
            if (i >= 64) {
                return Long.bitCount(j);
            }
            return Long.bitCount(j & ((1 << i) - 1));
        } else if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        } else {
            return Long.bitCount(this.b) + xi2Var.q(i - 64);
        }
    }

    @Override
    public final long r(long j, long j2) {
        return 0L;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        return ((md3) this.c).read(bArr, i, i2);
    }

    @Override
    public final void readFully(byte[] bArr, int i, int i2) {
        ((md3) this.c).c(bArr, i, i2, false);
    }

    public final void s() {
        if (((xi2) this.c) == null) {
            this.c = new xi2((byte) 0);
        }
    }

    @Override
    public final void t(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                l();
            }
            if (m41.a(profileActivity)) {
                m41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.s7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (m41.a(profileActivity)) {
            m41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.Z3();
        profileActivity.l4(true);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((xi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((xi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override
    public final long u(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final ua9 v(long j) {
        qj2 qj2Var = (qj2) this.c;
        int i = (int) j;
        return new ua9(qj2Var.c[i], qj2Var.b[i], null);
    }

    public final void w(hq7 hq7Var) {
        this.b++;
        Thread thread = new Thread(hq7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(hq7Var);
        thread.start();
    }

    public final boolean x(int i) {
        if (i >= 64) {
            s();
            return ((xi2) this.c).x(i - 64);
        } else if ((this.b & (1 << i)) != 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void x0(w6a w6aVar) {
        ((oa4) this.c).x0(new q8b(this, w6aVar, w6aVar));
    }

    public final void y(int i, boolean z) {
        boolean z2;
        if (i >= 64) {
            s();
            ((xi2) this.c).y(i - 64, z);
            return;
        }
        long j = this.b;
        if ((Long.MIN_VALUE & j) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            C(i);
        } else {
            a(i);
        }
        if (!z2 && ((xi2) this.c) == null) {
            return;
        }
        s();
        ((xi2) this.c).y(0, z2);
    }

    public final boolean z(int i) {
        boolean z;
        if (i >= 64) {
            s();
            return ((xi2) this.c).z(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        if ((j2 & j) != 0) {
            z = true;
        } else {
            z = false;
        }
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        xi2 xi2Var = (xi2) this.c;
        if (xi2Var != null) {
            if (xi2Var.x(0)) {
                C(63);
            }
            ((xi2) this.c).z(0);
        }
        return z;
    }

    @Override
    public final void dismiss() {
    }

    public xi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public xi2(md3 md3Var, long j) {
        this.a = (byte) 7;
        this.c = md3Var;
        p5f.f(md3Var.d >= j);
        this.b = j;
    }

    public xi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
