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
public final class wha extends FrameLayout implements tqb {
    public boolean E;
    public final ArrayList F;
    public int G;
    public final ArrayList H;
    public final SparseArray I;
    public final ArrayList J;
    public final ArrayList K;
    public final Stack L;
    private Path M;
    public isa N;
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
    public gg0 b;
    public StaticLayout b0;
    public int c;
    public s67 c0;
    public pk7 d;
    public final TextPaint d0;
    public final k86 e;
    public final TextPaint e0;
    public boolean f;
    public final TextPaint f0;
    public final TextPaint g0;
    public int h;
    public int h0;
    public StaticLayout i0;
    public int j0;
    public StaticLayout k0;
    public dn l0;
    public final wqb m0;
    public o86 n;
    public final boolean n0;
    public final ImageReceiver r;
    public boolean s;
    public final p46 w;
    public final vh2 x;
    public vha y;

    public wha(int i, wqb wqbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new k86(this);
        this.F = new ArrayList();
        this.H = new ArrayList();
        this.I = new SparseArray();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new Stack();
        this.M = new Path();
        this.O = -1;
        this.P = hm.L(10.0f);
        this.R = hm.L(30.0f);
        this.T = new AtomicReference();
        this.U = hm.L(30.0f);
        this.W = new AtomicReference();
        this.a0 = hm.L(30.0f);
        this.j0 = hm.L(30.0f);
        this.m0 = wqbVar;
        this.n0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.d0 = textPaint;
        textPaint.setTypeface(hm.o());
        textPaint.setColor(brb.v0(brb.G6, wqbVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.e0 = textPaint2;
        textPaint.setTextSize(hm.L(14.0f));
        textPaint2.setTextSize(hm.L(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.q0(hm.L(8.0f));
        this.w = new p46(0, wqbVar);
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.x = vh2Var;
        vh2Var.setVisibility(4);
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(2);
        boolean z = nd6.a0;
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
        addView(vh2Var, dve.d(24, 24.0f, i3, f, 44.0f, f2, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.f0 = textPaint3;
            textPaint3.setTextSize(hm.L(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.g0 = textPaint4;
        textPaint4.setTextSize(hm.L(13.0f));
    }

    public final void a(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("#")) {
                if (hm.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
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
            a(zn9.w(richText));
        } else if (richText instanceof TL_iv.textEmail) {
            a("mailto:" + ((TL_iv.textEmail) richText).email);
        } else if (richText instanceof TL_iv.textAutoEmail) {
            a("mailto:".concat(zn9.w(richText)));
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
        gg0 gg0Var = this.b;
        if (gg0Var != null) {
            removeCallbacks(gg0Var);
        }
        pk7 pk7Var = this.d;
        if (pk7Var != null) {
            removeCallbacks(pk7Var);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        vh2 vh2Var = this.x;
        if (vh2Var.getVisibility() != 0) {
            vh2Var.setVisibility(0);
        }
        vh2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        float f;
        isa isaVar;
        isa isaVar2;
        if (nd6.a0) {
            f = 8.0f;
        } else {
            f = hm.C;
        }
        int L = hm.L(f);
        e();
        this.N.q = new uha(this, (byte) 0);
        int i4 = i - L;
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
                        ((isa) obj).j(i4, i2 - this.U, sqrt, false);
                    }
                }
            } else {
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((isa) obj2).j(i4, i2 - this.R, sqrt, false);
                }
            }
        } else {
            float f2 = 0.0f;
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                Layout layout = (Layout) arrayList3.get(i8);
                f2 += layout.getLineBottom(layout.getLineCount() - 1);
                for (isa isaVar3 : (List) sparseArray.get(i8)) {
                    isaVar3.j(i4, ((i2 - this.G) - i3) + f2, sqrt, false);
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
                                ((isa) obj3).j(isaVar2.getBounds().centerX(), isaVar2.getBounds().centerY(), sqrt, false);
                            }
                        }
                    } else {
                        int size4 = arrayList.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj4 = arrayList.get(i11);
                            i11++;
                            ((isa) obj4).j(isaVar.getBounds().centerX(), isaVar.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        Layout layout2 = (Layout) arrayList3.get(i12);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        for (isa isaVar4 : (List) sparseArray.get(i12)) {
                            isaVar4.j(isaVar4.getBounds().centerX(), isaVar4.getBounds().centerY(), sqrt, false);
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

    public s67 getMessage() {
        return this.c0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.I();
        }
        this.l0 = hn.update(0, this, this.l0, this.k0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.K();
        }
        hn.release(this, this.l0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wha whaVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float L;
        float f6;
        int i;
        Canvas canvas2 = canvas;
        wqb wqbVar = this.m0;
        if (this.n0) {
            this.f0.setColor(brb.v0(brb.A6, wqbVar));
        }
        StaticLayout staticLayout = this.i0;
        int i2 = this.P;
        float f7 = 8.0f;
        if (staticLayout != null) {
            canvas2.save();
            if (nd6.a0) {
                f6 = 8.0f;
            } else {
                f6 = hm.C;
            }
            int L2 = hm.L(f6);
            if (nd6.a0) {
                i = 0;
            } else {
                i = this.h0;
            }
            canvas2.translate(L2 + i, i2);
            this.i0.draw(canvas2);
            canvas2.restore();
        }
        if (this.Q != null) {
            canvas2.save();
            if (nd6.a0) {
                f5 = 8.0f;
            } else {
                f5 = hm.C;
            }
            float L3 = hm.L(f5);
            if (nd6.a0) {
                StaticLayout staticLayout2 = this.i0;
                if (staticLayout2 == null) {
                    L = 0.0f;
                } else {
                    L = hm.L(4.0f) + staticLayout2.getWidth();
                }
                L3 += L;
            }
            canvas2.translate(L3, i2);
            this.Q.draw(canvas2);
            canvas2.restore();
        }
        if (this.b0 != null) {
            this.g0.setColor(brb.v0(brb.G6, wqbVar));
            canvas2.save();
            if (nd6.a0) {
                f4 = 8.0f;
            } else {
                f4 = hm.C;
            }
            canvas2.translate(hm.L(f4), this.a0);
            this.b0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout3 = this.S;
        TextPaint textPaint = this.e0;
        if (staticLayout3 != null) {
            textPaint.setColor(brb.v0(brb.G6, wqbVar));
            canvas2.save();
            if (nd6.a0) {
                f3 = 8.0f;
            } else {
                f3 = hm.C;
            }
            canvas2.translate(hm.L(f3), this.R);
            isa.g(this, false, textPaint.getColor(), -hm.L(2.0f), this.T, 0, this.S, this.J, canvas2, false);
            canvas2.restore();
        }
        if (this.V != null) {
            textPaint.setColor(brb.v0(brb.G6, wqbVar));
            canvas2.save();
            if (nd6.a0) {
                f2 = 8.0f;
            } else {
                f2 = hm.C;
            }
            canvas2.translate(hm.L(f2), this.U);
            isa.g(this, false, textPaint.getColor(), -hm.L(2.0f), this.W, 0, this.V, this.K, canvas2, false);
            whaVar = this;
            canvas2.restore();
        } else {
            whaVar = this;
        }
        ArrayList arrayList = whaVar.H;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(brb.v0(brb.J6, wqbVar));
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StaticLayout staticLayout4 = (StaticLayout) arrayList.get(i4);
                List<isa> list = (List) whaVar.I.get(i4);
                if (staticLayout4.getLineCount() > 0) {
                    canvas2.save();
                    if (nd6.a0) {
                        f = 8.0f;
                    } else {
                        f = hm.C;
                    }
                    canvas2.translate(hm.L(f), whaVar.G + i3);
                    whaVar.M.rewind();
                    if (list != null) {
                        for (isa isaVar : list) {
                            Rect bounds = isaVar.getBounds();
                            whaVar.M.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(whaVar.M, Region.Op.DIFFERENCE);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(whaVar.M);
                    whaVar.M.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((isa) list.get(0)).e(whaVar.M);
                    }
                    canvas2.clipPath(whaVar.M);
                    staticLayout4.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        for (isa isaVar2 : list) {
                            isaVar2.draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i3 += staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1);
                }
            }
            if (whaVar.e.g(canvas2)) {
                whaVar.invalidate();
            }
        }
        if (whaVar.k0 != null) {
            canvas2.save();
            if (!nd6.a0) {
                f7 = hm.C;
            }
            canvas2.translate(hm.L(f7), whaVar.j0);
            whaVar.k0.draw(canvas2);
            hn.drawAnimatedEmojis(canvas, whaVar.k0, whaVar.l0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        whaVar.w.draw(canvas2);
        if (whaVar.s) {
            whaVar.r.h(canvas2, null);
        }
        if (whaVar.E) {
            if (nd6.a0) {
                canvas2.drawLine(0.0f, whaVar.getMeasuredHeight() - 1, whaVar.getMeasuredWidth() - hm.L(hm.C), whaVar.getMeasuredHeight() - 1, brb.j0);
                return;
            }
            canvas.drawLine(hm.L(hm.C), whaVar.getMeasuredHeight() - 1, whaVar.getMeasuredWidth(), whaVar.getMeasuredHeight() - 1, brb.j0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wha.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wha.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(vha vhaVar) {
        this.y = vhaVar;
    }

    @Override
    public final void updateColors() {
        try {
            TextPaint textPaint = this.d0;
            if (textPaint != null) {
                textPaint.setColor(brb.v0(brb.G6, this.m0));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
