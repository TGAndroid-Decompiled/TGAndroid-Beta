package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class xjb {
    public final int a;
    public final rl1 b;
    public final ysb c;
    public final r69 d;
    public TL_account.TL_birthday e;
    public spb f;
    public spb[] g;
    public spb[] h;
    public boolean i;
    public spb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final h51 m;

    public xjb(int i, rl1 rl1Var, ysb ysbVar) {
        this.a = i;
        this.b = rl1Var;
        this.c = ysbVar;
        r69 r69Var = new r69(2131623955, gl.M(66.0f), gl.M(66.0f), true, null);
        this.d = r69Var;
        r69Var.C(false);
        this.m = new h51(rl1Var);
    }

    public final void a(Canvas canvas) {
        int M = gl.M(66.0f);
        rl1 rl1Var = this.b;
        int width = (rl1Var.getWidth() - M) / 2;
        r69 r69Var = this.d;
        r69Var.setBounds(width, gl.M(13.0f), width + M, gl.M(13.0f) + M);
        r69Var.draw(canvas);
        this.f.c((rl1Var.getWidth() - this.f.j()) / 2.0f, gl.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + gl.M(19.0f) + M + gl.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + gl.M(9.0f) + gl.M(9.0f) + i);
        }
        int width2 = (rl1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + gl.M(9.0f) + gl.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            spb spbVar = this.g[i3];
            spbVar.c(f2 - (spbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            spb spbVar2 = this.h[i3];
            spbVar2.c(f2 - (spbVar2.j() / 2.0f), gl.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + gl.M(26.0f);
            float M2 = gl.M(30.0f);
            float M3 = gl.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((rl1Var.getWidth() - j) / 2.0f, M3, (rl1Var.getWidth() + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, this.l);
            this.j.c(gl.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        ij.l(this.b.getContext(), ve6.M0(2131751629, null), ve6.M0(2131751628, null), this.e, new km9(this, (byte) 19), null, true, false, this.c).W0();
    }

    public final void c(a87 a87Var) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) a87Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        spb spbVar = new spb(TextUtils.concat(a87Var.v, ":"), 13.0f, null);
        spbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        spbVar.a();
        spbVar.o(gl.M(174.0f) - gl.M(32.0f));
        this.f = spbVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        spb[] spbVarArr = new spb[i];
        this.g = spbVarArr;
        this.h = new spb[i];
        spbVarArr[0] = new spb(ve6.M0(2131751631, null), 11.0f, null);
        this.h[0] = new spb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, gl.o());
        this.g[1] = new spb(ve6.M0(2131751630, null), 11.0f, null);
        spb[] spbVarArr2 = this.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748832, 2131750786, 2131748429, 2131754158, 2131748408, 2131748810, 2131748812, 2131753880, 2131745285, 2131747549, 2131747554, 2131751562};
        if (i3 >= 0 && i3 < 12) {
            valueOf = ve6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        spbVarArr2[1] = new spb(valueOf, 11.0f, gl.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new spb(ve6.M0(2131751626, null), 11.0f, null);
            this.h[2] = new spb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, gl.o());
        }
        this.i = !a87Var.O3();
        ysb ysbVar = this.c;
        if (ysbVar != null) {
            o = ysbVar.b();
        } else {
            o = ctb.I.o();
        }
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.l.setColor(ctb.p1(0.12f, i2));
        this.j = new spb(ve6.M0(2131744040, null), 14.0f, gl.o());
    }
}
