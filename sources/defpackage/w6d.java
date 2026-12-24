package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class w6d {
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
    public TL_wallet.nftItem b;
    public float b0;
    public final hm c;
    public float c0;
    public final ImageReceiver d;
    public final x6d d0;
    public final v6d e;
    public final v6d f;
    public final v6d g;
    public final v6d h;
    public final v6d i;
    public final v6d j;
    public final v6d k;
    public final v6d l;
    public final v6d m;
    public final v6d n;
    public final v6d o;
    public final v6d p;
    public final v6d q;
    public final v6d r;
    public final v6d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public w6d(x6d x6dVar, TL_wallet.nftItem nftitem) {
        e eVar = x6dVar.a;
        this.d0 = x6dVar;
        this.c = new hm(this, x6dVar, (byte) 7);
        this.d = new ImageReceiver(x6dVar.N);
        v6d v6dVar = new v6d(0.0f, 900.0f, 0.86f);
        this.e = v6dVar;
        v6d v6dVar2 = new v6d(0.0f, 900.0f, 0.86f);
        this.f = v6dVar2;
        v6d v6dVar3 = new v6d(1.0f, 420.0f, 0.78f);
        this.g = v6dVar3;
        v6d v6dVar4 = new v6d(1.0f, 700.0f, 0.9f);
        this.h = v6dVar4;
        v6d v6dVar5 = new v6d(0.0f, 700.0f, 0.9f);
        this.i = v6dVar5;
        v6d v6dVar6 = new v6d(0.0f, 380.0f, 0.82f);
        this.j = v6dVar6;
        v6d v6dVar7 = new v6d(0.0f, 30.0f, 1.0f);
        this.k = v6dVar7;
        v6d v6dVar8 = new v6d(0.0f, 520.0f, 0.62f);
        this.l = v6dVar8;
        v6d v6dVar9 = new v6d(0.0f, 300.0f, 1.0f);
        this.m = v6dVar9;
        v6d v6dVar10 = new v6d(0.0f, 150.0f, 0.82f);
        this.n = v6dVar10;
        v6d v6dVar11 = new v6d(0.0f, 150.0f, 0.82f);
        this.o = v6dVar11;
        v6d v6dVar12 = new v6d(0.0f, 240.0f, 1.0f);
        this.p = v6dVar12;
        v6d v6dVar13 = new v6d(0.0f, 700.0f, 1.0f);
        this.q = v6dVar13;
        v6d v6dVar14 = new v6d(1.0f, 260.0f, 1.0f);
        this.r = v6dVar14;
        this.s = new v6d[]{v6dVar, v6dVar2, v6dVar3, v6dVar4, v6dVar5, v6dVar6, v6dVar7, v6dVar8, v6dVar9, v6dVar10, v6dVar11, v6dVar12, v6dVar13, v6dVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = nftitem;
        this.a = nftitem.address;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = nftitem.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                this.t = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
            }
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                this.d.b0(gu5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        ztb ztbVar = new ztb(this, (byte) 26);
        hm hmVar = this.c;
        hmVar.h1 = ztbVar;
        this.d.h1 = ztbVar;
        hmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        hm hmVar2 = this.c;
        hmVar2.v0 = false;
        hmVar2.L(1);
        this.c.b0(gu5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (x6dVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        int i;
        x6d x6dVar = this.d0;
        RectF rectF = x6dVar.F;
        hm hmVar = this.c;
        Bitmap m = hmVar.m();
        if (m != null && !m.isRecycled()) {
            cd9 x = hmVar.x();
            if (x == null) {
                i = 0;
            } else {
                i = x.b0;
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
            this.x.drawBitmap(m, (Rect) null, rectF, x6dVar.E);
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
            xr3 xr3Var = y8d.a;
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
        xr3 xr3Var2 = y8d.a;
        if (xr3Var2 == null) {
            xr3Var2 = new xr3("walletStickerOutline", true);
            y8d.a = xr3Var2;
        }
        xr3Var2.postRunnable(new kha(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
