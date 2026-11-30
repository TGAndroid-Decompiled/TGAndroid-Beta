package defpackage;

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zb2 {
    public final boolean a;
    public final ImageReceiver b;
    public final rb0 c;
    public final RectF d;
    public final w41 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public hf0 k;
    public int l;
    public zb6 m;
    public boolean n;
    public final float[] o;

    public zb2(ec2 ec2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(ec2Var);
        this.b = imageReceiver;
        this.c = new rb0((kqb) null);
        this.d = new RectF();
        this.e = new w41(ec2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(gl.M(16.0f) / 2);
        if (ec2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        boolean z;
        int M;
        int i2;
        int i3;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M2 = i - gl.M(22.0f);
        this.j = gl.M(16.0f);
        StaticLayout X2 = ec2.X2(M2, ec2.Kd, str);
        this.f = X2;
        if (X2 != null) {
            int M3 = gl.M(4.0f) + ec2.N1(X2);
            M2 -= M3;
            this.j = ck9.w(6.0f, M3, this.j);
        }
        int i4 = 0;
        if (tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null) : !((userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null))) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        StaticLayout staticLayout = null;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            rb0 rb0Var = this.c;
            rb0Var.o(tLObject);
            imageReceiver.U(tLObject, rb0Var, null);
            M2 -= gl.M(21.0f);
            int i5 = this.j;
            if (this.f == null) {
                i3 = gl.M(6.0f);
            } else {
                i3 = 0;
            }
            this.j = ck9.w(21.0f, i3, i5);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder O3 = ec2.O3(charSequence2);
        int i6 = i / 2;
        if (O3 == null) {
            M = 0;
        } else {
            M = gl.M(4.0f) + Math.min(i6, (int) Math.ceil(ec2.Ld.measureText(O3, 0, O3.length())));
        }
        StaticLayout X22 = ec2.X2(M2 - M, textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M4 = gl.M(4.0f) + ec2.N1(X22);
            M2 -= M4;
            int i7 = this.j;
            if (this.f == null && !this.i) {
                i2 = gl.M(6.0f);
            } else {
                i2 = 0;
            }
            this.j = i2 + M4 + i7;
        }
        if (M2 > gl.M(24.0f)) {
            staticLayout = ec2.X2(Math.min(i6, M2), ec2.Ld, O3);
        }
        this.h = staticLayout;
        if (staticLayout != null) {
            int i8 = this.j;
            if (this.f == null && !this.i && this.g == null) {
                i4 = gl.M(6.0f);
            }
            this.j = ec2.N1(this.h) + i4 + i8;
        } else if (this.g == null && this.f == null) {
        } else {
            this.j -= gl.M(4.0f);
        }
    }
}
