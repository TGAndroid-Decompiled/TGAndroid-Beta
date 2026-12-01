package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;
public final class xja extends FrameLayout implements ssb {
    public boolean E;
    public final ArrayList F;
    public int G;
    public final ArrayList H;
    public final SparseArray I;
    public final ArrayList J;
    public final ArrayList K;
    public final Stack L;
    private Path M;
    public iua N;
    public int O;
    public final int P;
    public StaticLayout Q;
    public int R;
    public StaticLayout S;
    public final AtomicReference T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public qf0 b;
    public StaticLayout b0;
    public int c;
    public z77 c0;
    public f87 d;
    public final TextPaint d0;
    public final q96 e;
    public final TextPaint e0;
    public boolean f;
    public final TextPaint f0;
    public final TextPaint g0;
    public int h;
    public int h0;
    public StaticLayout i0;
    public int j0;
    public StaticLayout k0;
    public cm l0;
    public final vsb m0;
    public u96 n;
    public final boolean n0;
    public final ImageReceiver r;
    public boolean s;
    public final u56 w;
    public final qh2 x;
    public wja y;

    public xja(int i, vsb vsbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new q96(this);
        this.F = new ArrayList();
        this.H = new ArrayList();
        this.I = new SparseArray();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new Stack();
        this.M = new Path();
        this.O = -1;
        this.P = gl.M(10.0f);
        this.R = gl.M(30.0f);
        this.T = new AtomicReference();
        this.U = gl.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = gl.M(30.0f);
        this.j0 = gl.M(30.0f);
        this.m0 = vsbVar;
        this.n0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.d0 = textPaint;
        textPaint.setTypeface(gl.o());
        textPaint.setColor(zsb.v0(zsb.G6, vsbVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.e0 = textPaint2;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint2.setTextSize(gl.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(gl.M(8.0f));
        this.w = new u56(0, vsbVar);
        qh2 qh2Var = new qh2(21, vsbVar, context);
        this.x = qh2Var;
        qh2Var.setVisibility(4);
        qh2Var.b(-1, zsb.d6, zsb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(2);
        boolean z = ue6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i3 = i2 | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        if (z) {
            f2 = 44.0f;
        } else {
            f2 = 0.0f;
        }
        addView(qh2Var, rxe.d(24, 24.0f, i3, f, 44.0f, f2, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.f0 = textPaint3;
            textPaint3.setTextSize(gl.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.g0 = textPaint4;
        textPaint4.setTextSize(gl.M(13.0f));
    }

    public final void a(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("#")) {
                if (gl.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
                    trim = "http://".concat(trim);
                }
                this.F.add(SpannableString.valueOf(trim));
            }
        }
    }

    public final void b(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c((TL_iv.PageBlock) obj);
        }
    }

    public final void c(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            if (pageBlock instanceof TL_iv.pageBlockCover) {
                c(((TL_iv.pageBlockCover) pageBlock).cover);
                return;
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                b(((TL_iv.pageBlockBlockquoteBlocks) pageBlock).blocks);
                return;
            } else {
                return;
            }
        }
        d(pageBlock.text);
    }

    public final void d(TL_iv.RichText richText) {
        if (richText instanceof TL_iv.textUrl) {
            a(richText.url);
        } else if (richText instanceof TL_iv.textAutoUrl) {
            a(wp9.w(richText));
        } else if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
        } else if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(wp9.w(richText)));
        } else if (richText instanceof TL_iv.textConcat) {
            for (int i = 0; i < richText.texts.size(); i++) {
                d(richText.texts.get(i));
            }
        } else if ((richText instanceof TL_iv.textBold) || (richText instanceof TL_iv.textItalic) || (richText instanceof TL_iv.textUnderline) || (richText instanceof TL_iv.textStrike) || (richText instanceof TL_iv.textFixed) || (richText instanceof TL_iv.textSubscript) || (richText instanceof TL_iv.textSuperscript) || (richText instanceof TL_iv.textMarked) || (richText instanceof TL_iv.textAnchor)) {
            d(richText.text);
        }
    }

    public final void e() {
        this.e.e(true);
        this.h = -1;
        this.n = null;
        this.f = false;
        this.a = false;
        qf0 qf0Var = this.b;
        if (qf0Var != null) {
            removeCallbacks(qf0Var);
        }
        f87 f87Var = this.d;
        if (f87Var != null) {
            removeCallbacks(f87Var);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        qh2 qh2Var = this.x;
        if (qh2Var.getVisibility() != 0) {
            qh2Var.setVisibility(0);
        }
        qh2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        float f;
        iua iuaVar;
        iua iuaVar2;
        if (ue6.a0) {
            f = 8.0f;
        } else {
            f = gl.C;
        }
        int M = gl.M(f);
        e();
        this.N.q = new vja(this, (byte) 0);
        int i4 = i - M;
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        int i5 = this.O;
        SparseArray sparseArray = this.I;
        ArrayList arrayList = this.J;
        ArrayList arrayList2 = this.K;
        ArrayList arrayList3 = this.H;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ((iua) obj).k(i4, i2 - this.U, sqrt, false);
                    }
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((iua) obj2).k(i4, i2 - this.R, sqrt, false);
                }
            }
        } else {
            float f2 = 0.0f;
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                Layout layout = (Layout) arrayList3.get(i8);
                f2 += layout.getLineBottom(layout.getLineCount() - 1);
                for (iua iuaVar3 : (List) sparseArray.get(i8)) {
                    iuaVar3.k(i4, ((i2 - this.G) - i3) + f2, sqrt, false);
                }
            }
        }
        for (int i9 = 0; i9 <= 2; i9++) {
            if (i9 != this.O) {
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            int size3 = arrayList2.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                Object obj3 = arrayList2.get(i10);
                                i10++;
                                ((iua) obj3).k(iuaVar2.getBounds().centerX(), iuaVar2.getBounds().centerY(), sqrt, false);
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            ((iua) obj4).k(iuaVar.getBounds().centerX(), iuaVar.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        Layout layout2 = (Layout) arrayList3.get(i12);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        for (iua iuaVar4 : (List) sparseArray.get(i12)) {
                            iuaVar4.k(iuaVar4.getBounds().centerX(), iuaVar4.getBounds().centerY(), sqrt, false);
                        }
                    }
                }
            }
        }
        this.O = -1;
        this.N = null;
    }

    public ImageReceiver getLinkImageView() {
        return this.r;
    }

    public z77 getMessage() {
        return this.c0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.I();
        }
        this.l0 = gm.update(0, this, this.l0, this.k0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.K();
        }
        gm.release(this, this.l0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xja xjaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float M;
        float f6;
        int i;
        Canvas canvas2 = canvas;
        vsb vsbVar = this.m0;
        if (this.n0) {
            this.f0.setColor(zsb.v0(zsb.A6, vsbVar));
        }
        StaticLayout staticLayout = this.i0;
        int i2 = this.P;
        float f7 = 8.0f;
        if (staticLayout != null) {
            canvas2.save();
            if (ue6.a0) {
                f6 = 8.0f;
            } else {
                f6 = gl.C;
            }
            int M2 = gl.M(f6);
            if (ue6.a0) {
                i = 0;
            } else {
                i = this.h0;
            }
            canvas2.translate(M2 + i, i2);
            this.i0.draw(canvas2);
            canvas2.restore();
        }
        if (this.Q != null) {
            canvas2.save();
            if (ue6.a0) {
                f5 = 8.0f;
            } else {
                f5 = gl.C;
            }
            float M3 = gl.M(f5);
            if (ue6.a0) {
                StaticLayout staticLayout2 = this.i0;
                if (staticLayout2 == null) {
                    M = 0.0f;
                } else {
                    M = gl.M(4.0f) + staticLayout2.getWidth();
                }
                M3 += M;
            }
            canvas2.translate(M3, i2);
            this.Q.draw(canvas2);
            canvas2.restore();
        }
        if (this.b0 != null) {
            this.g0.setColor(zsb.v0(zsb.G6, vsbVar));
            canvas2.save();
            if (ue6.a0) {
                f4 = 8.0f;
            } else {
                f4 = gl.C;
            }
            canvas2.translate(gl.M(f4), this.a0);
            this.b0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout3 = this.S;
        TextPaint textPaint = this.e0;
        if (staticLayout3 != null) {
            textPaint.setColor(zsb.v0(zsb.G6, vsbVar));
            canvas2.save();
            if (ue6.a0) {
                f3 = 8.0f;
            } else {
                f3 = gl.C;
            }
            canvas2.translate(gl.M(f3), this.R);
            iua.h(this, false, textPaint.getColor(), -gl.M(2.0f), this.T, 0, this.S, this.J, canvas2, false);
            canvas2.restore();
        }
        if (this.V != null) {
            textPaint.setColor(zsb.v0(zsb.G6, vsbVar));
            canvas2.save();
            if (ue6.a0) {
                f2 = 8.0f;
            } else {
                f2 = gl.C;
            }
            canvas2.translate(gl.M(f2), this.U);
            iua.h(this, false, textPaint.getColor(), -gl.M(2.0f), this.W, 0, this.V, this.K, canvas2, false);
            xjaVar = this;
            canvas2.restore();
        } else {
            xjaVar = this;
        }
        ArrayList arrayList = xjaVar.H;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(zsb.v0(zsb.J6, vsbVar));
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StaticLayout staticLayout4 = (StaticLayout) arrayList.get(i4);
                List<iua> list = (List) xjaVar.I.get(i4);
                if (staticLayout4.getLineCount() > 0) {
                    canvas2.save();
                    if (ue6.a0) {
                        f = 8.0f;
                    } else {
                        f = gl.C;
                    }
                    canvas2.translate(gl.M(f), xjaVar.G + i3);
                    xjaVar.M.rewind();
                    if (list != null) {
                        for (iua iuaVar : list) {
                            Rect bounds = iuaVar.getBounds();
                            xjaVar.M.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(xjaVar.M, Region.Op.DIFFERENCE);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(xjaVar.M);
                    xjaVar.M.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((iua) list.get(0)).e(xjaVar.M);
                    }
                    canvas2.clipPath(xjaVar.M);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        for (iua iuaVar2 : list) {
                            iuaVar2.draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i3 += staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1);
                }
            }
            if (xjaVar.e.g(canvas2)) {
                xjaVar.invalidate();
            }
        }
        if (xjaVar.k0 != null) {
            canvas2.save();
            if (!ue6.a0) {
                f7 = gl.C;
            }
            canvas2.translate(gl.M(f7), xjaVar.j0);
            xjaVar.k0.draw(canvas2);
            gm.drawAnimatedEmojis(canvas, xjaVar.k0, xjaVar.l0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        xjaVar.w.draw(canvas2);
        if (xjaVar.s) {
            xjaVar.r.h(canvas2, null);
        }
        if (xjaVar.E) {
            if (ue6.a0) {
                canvas2.drawLine(0.0f, xjaVar.getMeasuredHeight() - 1, xjaVar.getMeasuredWidth() - gl.M(gl.C), xjaVar.getMeasuredHeight() - 1, zsb.j0);
                return;
            }
            canvas.drawLine(gl.M(gl.C), xjaVar.getMeasuredHeight() - 1, xjaVar.getMeasuredWidth(), xjaVar.getMeasuredHeight() - 1, zsb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.Q;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.S != null) {
            sb.append(", ");
            sb.append(this.S.getText());
        }
        if (this.V != null) {
            sb.append(", ");
            sb.append(this.V.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        if (this.x.a.q) {
            accessibilityNodeInfo.setChecked(true);
            accessibilityNodeInfo.setCheckable(true);
        }
    }

    @Override
    public final void onMeasure(int r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xja.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xja.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(wja wjaVar) {
        this.y = wjaVar;
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.d0;
            if (textPaint != null) {
                textPaint.setColor(zsb.v0(zsb.G6, this.m0));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
