package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ws extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final gf0 d;
    public final u29 e;
    public final u29 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public vs w;
    public boolean x;

    public ws(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            u29 u29Var = new u29(context);
            this.f = u29Var;
            this.n = u29Var;
            u29Var.setText(fg6.M0(2131754479, null));
            qwb.X(u29Var, svb.Hi, null);
            u29Var.setProgressColor(svb.x0(null, svb.Ci, false));
            int i = svb.Di;
            int x0 = svb.x0(null, i, false);
            svb.x0(null, svb.Fi, false);
            u29Var.setBackground(jvb.e(x0, 14.0f));
            Drawable background = u29Var.getBackground();
            mwb M = qwb.M(i);
            u29Var.setBackground(background);
            qwb.j(u29Var, background, M, null, null);
            addView(u29Var, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = ul.M(60.0f);
            u29 u29Var2 = new u29(context);
            this.e = u29Var2;
            u29Var2.setAllCaps(false);
            u29Var2.setMinWidth(M2);
            u29Var2.setMinimumWidth(M2);
            u29Var2.setTextSize(1, 14.0f);
            int i2 = svb.Gi;
            qwb.X(u29Var2, i2, null);
            u29Var2.setText(fg6.M0(2131744454, null));
            kg0 I0 = svb.I0(ul.M(3.0f), svb.x0(null, i2, false));
            mwb g = qwb.g(i2, 25);
            u29Var2.setBackground(I0);
            qwb.j(u29Var2, I0, null, g, null);
            u29Var2.setTypeface(ul.o());
            gbf.a(u29Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            u29Var2.setOutlineProvider(null);
            addView(u29Var2, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 10);
            u29Var.setOnClickListener(k1Var);
            u29Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        qwb.X(textView, svb.G6, null);
        er8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(n0f.y());
        addView(textView, n0f.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qwb.X(textView2, svb.z6, null);
        er8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(n0f.y());
        addView(textView2, n0f.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.setAspectFit(true);
        gf0Var.setLayerNum(1);
        addView(gf0Var, n0f.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        vs vsVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (vsVar = this.w) != null) {
                o oVar = (o) vsVar;
                zs zsVar = ((ys) oVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
                qm6 qm6Var = zsVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (qm6Var.h(stickerSetCovered.set.id) < 0) {
                        u29 u29Var = this.f;
                        if (u29Var != null) {
                            u29Var.a(true, true);
                        }
                        qm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) zsVar).currentAccount;
                yw6 d0 = yw6.d0(i);
                Activity parentActivity = zsVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                d0.i2(parentActivity, stickerSetCovered, i2, zsVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        sr5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(fg6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(fg6.G(i, "Stickers", new Object[0]));
        }
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            ArrayList<TLRPC.Document> arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
            if (arrayList == null) {
                return;
            }
            long j = stickerSetCovered.set.thumb_document_id;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    document = arrayList.get(i2);
                    if (document != null && document.id == j) {
                        break;
                    }
                    i2++;
                } else {
                    document = null;
                    break;
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        } else {
            document = stickerSetCovered.cover;
            if (document == null) {
                if (!stickerSetCovered.covers.isEmpty()) {
                    document = stickerSetCovered.covers.get(0);
                } else {
                    document = null;
                }
            }
        }
        gf0 gf0Var = this.d;
        if (document != null) {
            TLObject x = df4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            xnb d = sr3.d(stickerSetCovered.set.thumbs, svb.a7, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = sr5.c(df4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = sr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (k97.L2(document, true) || k97.N4(document))) {
                if (d != null) {
                    gf0Var.q(sr5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    gf0Var.j(sr5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                gf0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                gf0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        gf0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        u29 u29Var;
        if (this.a) {
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            boolean z2 = this.x;
            float f = 0.0f;
            float f2 = 1.0f;
            if (!z2) {
                f2 = 0.0f;
                f = 1.0f;
            }
            int i2 = 4;
            u29 u29Var2 = this.f;
            u29 u29Var3 = this.e;
            if (z) {
                if (z2) {
                    u29Var = u29Var3;
                } else {
                    u29Var = u29Var2;
                }
                this.n = u29Var;
                u29Var2.setVisibility(0);
                u29Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u29Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u29Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(u29Var3, property3, fArr), ObjectAnimator.ofFloat(u29Var2, property, f), ObjectAnimator.ofFloat(u29Var2, property2, f), ObjectAnimator.ofFloat(u29Var2, property3, f));
                this.r.addListener(new h0(this, (byte) 10));
                this.r.setInterpolator(new OvershootInterpolator(1.02f));
                this.r.start();
                return;
            }
            if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            u29Var3.setVisibility(i);
            u29Var3.setAlpha(f2);
            u29Var3.setScaleX(f2);
            u29Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            u29Var2.setVisibility(i2);
            u29Var2.setAlpha(f);
            u29Var2.setScaleX(f);
            u29Var2.setScaleY(f);
        }
    }

    public TLRPC.StickerSetCovered getStickersSet() {
        return this.s;
    }

    @Override
    public final boolean isChecked() {
        return this.x;
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (this.a && view == this.b) {
            i2 += Math.max(this.f.getMeasuredWidth(), this.e.getMeasuredWidth());
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(vs vsVar) {
        this.w = vsVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
