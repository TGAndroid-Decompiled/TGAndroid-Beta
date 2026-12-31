package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
public final class x1g {
    public int[] A;
    public int[] B;
    public boolean C;
    public boolean D;
    public int E;
    Path F;
    public Bitmap G;
    public byte H;
    public long I;
    public long J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final String a;
    public float a0;
    public wud b;
    public float b0;
    public final vm c;
    public float c0;
    public final ImageReceiver d;
    public final y1g d0;
    public final w1g e;
    public final w1g f;
    public final w1g g;
    public final w1g h;
    public final w1g i;
    public final w1g j;
    public final w1g k;
    public final w1g l;
    public final w1g m;
    public final w1g n;
    public final w1g o;
    public final w1g p;
    public final w1g q;
    public final w1g r;
    public final w1g[] s;
    public final twc t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public x1g(y1g y1gVar, wud wudVar) {
        e eVar = y1gVar.a;
        this.d0 = y1gVar;
        this.c = new vm(this, y1gVar, (byte) 7);
        this.d = new ImageReceiver(y1gVar.Q);
        w1g w1gVar = new w1g(0.0f, 900.0f, 0.86f);
        this.e = w1gVar;
        w1g w1gVar2 = new w1g(0.0f, 900.0f, 0.86f);
        this.f = w1gVar2;
        w1g w1gVar3 = new w1g(1.0f, 420.0f, 0.78f);
        this.g = w1gVar3;
        w1g w1gVar4 = new w1g(1.0f, 700.0f, 0.9f);
        this.h = w1gVar4;
        w1g w1gVar5 = new w1g(0.0f, 700.0f, 0.9f);
        this.i = w1gVar5;
        w1g w1gVar6 = new w1g(0.0f, 380.0f, 0.82f);
        this.j = w1gVar6;
        w1g w1gVar7 = new w1g(0.0f, 30.0f, 1.0f);
        this.k = w1gVar7;
        w1g w1gVar8 = new w1g(0.0f, 520.0f, 0.62f);
        this.l = w1gVar8;
        w1g w1gVar9 = new w1g(0.0f, 300.0f, 1.0f);
        this.m = w1gVar9;
        w1g w1gVar10 = new w1g(0.0f, 150.0f, 0.82f);
        this.n = w1gVar10;
        w1g w1gVar11 = new w1g(0.0f, 150.0f, 0.82f);
        this.o = w1gVar11;
        w1g w1gVar12 = new w1g(0.0f, 240.0f, 1.0f);
        this.p = w1gVar12;
        w1g w1gVar13 = new w1g(0.0f, 700.0f, 1.0f);
        this.q = w1gVar13;
        w1g w1gVar14 = new w1g(1.0f, 260.0f, 1.0f);
        this.r = w1gVar14;
        this.s = new w1g[]{w1gVar, w1gVar2, w1gVar3, w1gVar4, w1gVar5, w1gVar6, w1gVar7, w1gVar8, w1gVar9, w1gVar10, w1gVar11, w1gVar12, w1gVar13, w1gVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = wudVar;
        this.a = wudVar.address;
        ArrayList<hwc> arrayList = wudVar.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            hwc hwcVar = arrayList.get(i);
            i++;
            hwc hwcVar2 = hwcVar;
            if (hwcVar2 instanceof twc) {
                this.t = (twc) hwcVar2;
            }
            if (hwcVar2 instanceof zwc) {
                this.d.b0(tq5.c(((zwc) hwcVar2).document), "60_60_firstframe", null, null, wudVar.gift, 1);
            }
        }
        gpf gpfVar = new gpf(this, (byte) 6);
        vm vmVar = this.c;
        vmVar.k1 = gpfVar;
        this.d.k1 = gpfVar;
        vmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        vm vmVar2 = this.c;
        vmVar2.y0 = false;
        vmVar2.L(1);
        this.c.b0(tq5.c(roe.b(wudVar.gift)), "120_120_nolimit", null, null, wudVar.gift, 1);
        if (y1gVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        y1g y1gVar = this.d0;
        RectF rectF = y1gVar.I;
        vm vmVar = this.c;
        Bitmap m = vmVar.m();
        if (m != null && !m.isRecycled()) {
            a79 x = vmVar.x();
            if (x == null) {
                i = 0;
            } else {
                i = x.e0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == m && this.E == i) {
                return this.u;
            }
            this.G = m;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(m, (Rect) null, rectF, y1gVar.H);
            if (this.C) {
                this.D = true;
            } else {
                c();
            }
            return this.u;
        }
        return this.u;
    }

    public final boolean b() {
        byte b = this.H;
        if (b == 2 || b == 1) {
            return true;
        }
        return false;
    }

    public final void c() {
        int[] iArr;
        boolean z;
        int[] iArr2 = this.y;
        if (iArr2 == null) {
            int[] iArr3 = new int[82944];
            this.y = iArr3;
            this.z = new int[82944];
            this.A = new int[82944];
            uq3 uq3Var = v3g.a;
            this.B = new int[288];
            iArr = iArr3;
        } else {
            iArr = iArr2;
        }
        this.v.getPixels(iArr, 0, 288, 0, 0, 288, 288);
        this.C = true;
        this.D = false;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr4 = this.y;
        int[] iArr5 = this.z;
        int[] iArr6 = this.A;
        ?? r8 = this.B;
        uq3 uq3Var2 = v3g.a;
        if (uq3Var2 == null) {
            uq3Var2 = new uq3("walletStickerOutline", true);
            v3g.a = uq3Var2;
        }
        uq3Var2.postRunnable(new oaa(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
