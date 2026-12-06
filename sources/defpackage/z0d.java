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
public final class z0d {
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
    public final am c;
    public float c0;
    public final ImageReceiver d;
    public final a1d d0;
    public final y0d e;
    public final y0d f;
    public final y0d g;
    public final y0d h;
    public final y0d i;
    public final y0d j;
    public final y0d k;
    public final y0d l;
    public final y0d m;
    public final y0d n;
    public final y0d o;
    public final y0d p;
    public final y0d q;
    public final y0d r;
    public final y0d[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public z0d(a1d a1dVar, TL_wallet.nftItem nftitem) {
        e eVar = a1dVar.a;
        this.d0 = a1dVar;
        this.c = new am(this, a1dVar, (byte) 7);
        this.d = new ImageReceiver(a1dVar.N);
        y0d y0dVar = new y0d(0.0f, 900.0f, 0.86f);
        this.e = y0dVar;
        y0d y0dVar2 = new y0d(0.0f, 900.0f, 0.86f);
        this.f = y0dVar2;
        y0d y0dVar3 = new y0d(1.0f, 420.0f, 0.78f);
        this.g = y0dVar3;
        y0d y0dVar4 = new y0d(1.0f, 700.0f, 0.9f);
        this.h = y0dVar4;
        y0d y0dVar5 = new y0d(0.0f, 700.0f, 0.9f);
        this.i = y0dVar5;
        y0d y0dVar6 = new y0d(0.0f, 380.0f, 0.82f);
        this.j = y0dVar6;
        y0d y0dVar7 = new y0d(0.0f, 30.0f, 1.0f);
        this.k = y0dVar7;
        y0d y0dVar8 = new y0d(0.0f, 520.0f, 0.62f);
        this.l = y0dVar8;
        y0d y0dVar9 = new y0d(0.0f, 300.0f, 1.0f);
        this.m = y0dVar9;
        y0d y0dVar10 = new y0d(0.0f, 150.0f, 0.82f);
        this.n = y0dVar10;
        y0d y0dVar11 = new y0d(0.0f, 150.0f, 0.82f);
        this.o = y0dVar11;
        y0d y0dVar12 = new y0d(0.0f, 240.0f, 1.0f);
        this.p = y0dVar12;
        y0d y0dVar13 = new y0d(0.0f, 700.0f, 1.0f);
        this.q = y0dVar13;
        y0d y0dVar14 = new y0d(1.0f, 260.0f, 1.0f);
        this.r = y0dVar14;
        this.s = new y0d[]{y0dVar, y0dVar2, y0dVar3, y0dVar4, y0dVar5, y0dVar6, y0dVar7, y0dVar8, y0dVar9, y0dVar10, y0dVar11, y0dVar12, y0dVar13, y0dVar14};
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
                this.d.d0(sr5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        a1c a1cVar = new a1c(this, (byte) 17);
        am amVar = this.c;
        amVar.h1 = a1cVar;
        this.d.h1 = a1cVar;
        amVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        am amVar2 = this.c;
        amVar2.v0 = false;
        amVar2.M(1);
        this.c.d0(sr5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (a1dVar.isAttachedToWindow()) {
            this.c.I();
            this.d.I();
        }
    }

    public final Bitmap a() {
        int i;
        a1d a1dVar = this.d0;
        RectF rectF = a1dVar.F;
        am amVar = this.c;
        Bitmap n = amVar.n();
        if (n != null && !n.isRecycled()) {
            d99 y = amVar.y();
            if (y == null) {
                i = 0;
            } else {
                i = y.b0;
            }
            Bitmap bitmap = this.v;
            if (bitmap != null && this.G == n && this.E == i) {
                return this.u;
            }
            this.G = n;
            this.E = i;
            if (bitmap == null) {
                this.v = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                this.x = new Canvas(this.v);
            }
            this.v.eraseColor(0);
            rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
            this.x.drawBitmap(n, (Rect) null, rectF, a1dVar.E);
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
            br3 br3Var = z2d.a;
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
        br3 br3Var2 = z2d.a;
        if (br3Var2 == null) {
            br3Var2 = new br3("walletStickerOutline", true);
            z2d.a = br3Var2;
        }
        br3Var2.postRunnable(new cea(this, iArr4, iArr5, iArr6, (Serializable) r8, z, (byte) 15));
    }
}
