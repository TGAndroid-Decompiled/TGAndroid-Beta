package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class y67 extends FrameLayout implements ss7, tue {
    public int H;
    public int I;
    public int J;
    public CharSequence K;
    public int L;
    public SpannableStringBuilder M;
    public int N;
    public boolean O;
    public ValueAnimator P;
    public float Q;
    public Rect R;
    public Rect S;
    public final int a;
    public q6c b;
    public final Rect c;
    public en d;
    public boolean e;
    public final ge6 f;
    public final TextPaint h;
    public final CharSequence n;
    public StaticLayout r;
    public final String s;
    public SpannableStringBuilder w;
    public StaticLayout x;
    public int y;

    public y67(int i, int i2, wue wueVar, Context context, ArrayList arrayList) {
        super(context);
        String M0;
        String str;
        TLRPC.Document document;
        dpd o0;
        rzc rzcVar;
        ArrayList<TLRPC.Document> arrayList2;
        String G;
        this.c = new Rect();
        this.e = false;
        this.N = -1;
        this.O = true;
        this.Q = 0.0f;
        this.a = i;
        int i3 = ave.c6;
        rq9 W = ave.W(ave.u0(i3, wueVar), 0, 16);
        xve M = bwe.M(i3);
        setBackground(W);
        bwe.j(this, W, null, M, wueVar);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setColor(ave.u0(ave.y8, wueVar));
        if (arrayList.size() > 1) {
            if (i2 == 0) {
                G = rf6.G(arrayList.size(), "MessageContainsEmojiPacks", new Object[0]);
            } else {
                G = rf6.G(arrayList.size(), "MessageContainsReactionsPacks", new Object[0]);
            }
            SpannableStringBuilder X2 = pm.X2(G);
            this.n = X2;
            xef[] xefVarArr = (xef[]) X2.getSpans(0, X2.length(), xef.class);
            for (int i4 = 0; xefVarArr != null && i4 < xefVarArr.length; i4++) {
                int spanStart = X2.getSpanStart(xefVarArr[i4]);
                int spanEnd = X2.getSpanEnd(xefVarArr[i4]);
                X2.removeSpan(xefVarArr[i4]);
                X2.setSpan(new ul2(this), spanStart, spanEnd, 33);
            }
        } else if (arrayList.size() == 1) {
            if (i2 == 0) {
                M0 = rf6.M0(2131748203, null);
            } else if (i2 == 3) {
                M0 = rf6.M0(2131748199, null);
            } else {
                M0 = rf6.M0(2131748198, null);
            }
            String[] split = M0.split("%s");
            if (split.length <= 1) {
                this.n = M0;
                return;
            }
            q6c q6cVar = (q6c) arrayList.get(0);
            this.b = q6cVar;
            if (q6cVar != null && (o0 = cw6.e0(i).o0(this.b, false)) != null && (rzcVar = o0.set) != null) {
                str = rzcVar.title;
                int i5 = 0;
                while (true) {
                    ArrayList<TLRPC.Document> arrayList3 = o0.documents;
                    if (arrayList3 == null || i5 >= arrayList3.size()) {
                        break;
                    } else if (o0.documents.get(i5).id == o0.set.thumb_document_id) {
                        document = o0.documents.get(i5);
                        break;
                    } else {
                        i5++;
                    }
                }
                document = null;
                if (document == null && (arrayList2 = o0.documents) != null && arrayList2.size() > 0) {
                    document = o0.documents.get(0);
                }
            } else {
                str = null;
                document = null;
            }
            if (str != null && document != null) {
                SpannableString spannableString = new SpannableString(z77.V(document));
                spannableString.setSpan(new w67(this, document, this.h.getFontMetricsInt()), 0, spannableString.length(), 33);
                en l = en.l(i, 0, document);
                this.d = l;
                bwe.x(this, l, ave.h6, wueVar, PorterDuff.Mode.SRC_IN);
                this.d.b(this);
                SpannableString spannableString2 = new SpannableString(str);
                spannableString2.setSpan(new ul2(this), 0, spannableString2.length(), 33);
                this.n = new SpannableStringBuilder().append((CharSequence) split[0]).append((CharSequence) spannableString).append(' ').append((CharSequence) spannableString2).append((CharSequence) split[1]);
                this.Q = 1.0f;
                this.b = null;
                return;
            }
            this.n = split[0];
            this.s = split[1];
            ge6 ge6Var = new ge6(wueVar);
            this.f = ge6Var;
            ge6Var.l = ave.A8;
            ge6Var.m = ave.c6;
            ge6Var.j(4.0f);
        } else if (i2 == 4) {
            this.n = pm.S2(rf6.M0(2131744283, null), ave.Rc, 2, null, wueVar);
        }
    }

    public final int a(int i, boolean z) {
        int i2;
        float f;
        float f2;
        int i3 = 0;
        if (i <= 0) {
            return 0;
        }
        CharSequence charSequence = this.K;
        TextPaint textPaint = this.h;
        CharSequence charSequence2 = this.n;
        if (charSequence2 != charSequence || this.J != i) {
            if (charSequence2 != null) {
                StaticLayout staticLayout = new StaticLayout(charSequence2, 0, charSequence2.length(), textPaint, Math.max(i, 0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.r = staticLayout;
                ge6 ge6Var = this.f;
                if (ge6Var != null && this.S == null) {
                    int lineCount = staticLayout.getLineCount() - 1;
                    this.y = pm.M(2.0f) + ((int) this.r.getPrimaryHorizontal(charSequence2.length()));
                    this.H = this.r.getLineTop(lineCount);
                    this.I = r3 - this.H;
                    float min = Math.min(pm.M(100.0f), this.r.getWidth() - this.y);
                    Rect rect = this.R;
                    if (rect == null) {
                        rect = new Rect();
                        this.R = rect;
                    }
                    int i4 = this.y;
                    rect.set(i4, this.H, (int) (i4 + min), r3);
                    ge6Var.setBounds(this.R);
                    this.e = true;
                }
            } else {
                this.r = null;
                this.e = false;
            }
            this.K = charSequence2;
            this.J = i;
        }
        SpannableStringBuilder spannableStringBuilder = this.w;
        if (spannableStringBuilder != this.M || this.L != i) {
            if (spannableStringBuilder != null) {
                SpannableStringBuilder spannableStringBuilder2 = this.w;
                i2 = i;
                this.x = new StaticLayout(spannableStringBuilder2, 0, spannableStringBuilder2.length(), textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            } else {
                i2 = i;
                this.x = null;
            }
            this.M = this.w;
            this.L = i2;
        }
        StaticLayout staticLayout2 = this.r;
        if (staticLayout2 != null) {
            i3 = staticLayout2.getHeight();
        }
        StaticLayout staticLayout3 = this.x;
        if (staticLayout3 != null) {
            float height = staticLayout3.getHeight() - this.I;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = this.Q;
            }
            f = height * f2;
        } else {
            f = 0.0f;
        }
        return i3 + ((int) f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.y8));
    }

    @Override
    public final void didReceivedNotification(int r8, int r9, java.lang.Object... r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y67.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.b(this);
        }
        ws7.f(this.a).b(this, ws7.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.o(this);
        }
        ws7.f(this.a).n(this, ws7.D0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (this.r != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            TextPaint textPaint = this.h;
            textPaint.setAlpha(255);
            this.r.draw(canvas);
            ge6 ge6Var = this.f;
            if (ge6Var != null && this.e) {
                ge6Var.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                Rect rect2 = this.R;
                if (rect2 != null && (rect = this.S) != null) {
                    float f = this.Q;
                    Rect rect3 = pm.Q;
                    pm.a2(rect2, rect, f, rect3);
                    ge6Var.setBounds(rect3);
                }
                ge6Var.draw(canvas);
                invalidate();
            }
            if (this.x != null) {
                canvas.save();
                canvas.translate(0.0f, this.H);
                textPaint.setAlpha((int) (this.Q * 255.0f));
                this.x.draw(canvas);
                canvas.restore();
            }
            en enVar = this.d;
            if (enVar != null) {
                enVar.setAlpha((int) (this.Q * 255.0f));
                this.d.setBounds(this.c);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        int size = View.MeasureSpec.getSize(i);
        if (this.O && (i3 = this.N) > 0) {
            size = Math.min(size, i3);
        }
        this.N = size;
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + a(paddingLeft, false), 1073741824));
    }

    @Override
    public final void updateColors() {
        TextPaint textPaint = this.h;
        if (textPaint != null) {
            try {
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ave.v0(null, ave.y8, false));
                textPaint.setAlpha(alpha);
                invalidate();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
