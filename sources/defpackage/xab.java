package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xab extends FrameLayout implements evb {
    public final TextView E;
    public final TextView F;
    public final dr8 G;
    public final ImageView H;
    public AnimatorSet I;
    public final byte a;
    public final v79 b;
    public final TextView c;
    public final bf0 d;
    public final di2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    public xab(Context context, int i) {
        super(context);
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f3;
        float f4;
        int i8;
        int i9;
        int i10;
        int i11;
        this.w = new Rect();
        this.a = i;
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setAspectFit(true);
        bf0Var.setLayerNum(1);
        boolean z = ag6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i12 = i2 | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 13.0f;
        }
        if (z) {
            f2 = 13.0f;
        } else {
            f2 = 0.0f;
        }
        addView(bf0Var, j0f.d(40, 40.0f, i12, f, 9.0f, f2, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i13 = lvb.Mi;
                fg0 f0 = lvb.f0(lvb.w0(null, i13, false), 1, -1);
                fwb M = jwb.M(i13);
                imageView.setBackground(f0);
                jwb.j(imageView, f0, null, M, null);
            }
            if (i == 1) {
                int i14 = lvb.Li;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                jwb.s(imageView, i14, null, mode);
                imageView.setImageResource(2131232049);
                imageView.setContentDescription(ag6.M0(2131754834, null));
                if (ag6.a0) {
                    i11 = 3;
                } else {
                    i11 = 5;
                }
                addView(imageView, j0f.e(40, 40, i11 | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(2131231634);
                jwb.s(imageView2, i14, null, mode);
                addView(imageView2, j0f.h(58.0f, 58.0f, 8388613));
                di2 di2Var = new di2(21, null, context);
                this.e = di2Var;
                di2Var.b(-1, lvb.d6, lvb.k7);
                di2Var.setDrawUnchecked(false);
                di2Var.setDrawBackgroundAsArc(3);
                addView(di2Var, j0f.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                jwb.s(imageView, lvb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131231201);
                boolean z2 = ag6.a0;
                if (z2) {
                    i8 = 3;
                } else {
                    i8 = 5;
                }
                int i15 = i8 | 48;
                if (z2) {
                    i9 = 10;
                } else {
                    i9 = 0;
                }
                float f5 = i9;
                if (z2) {
                    i10 = 0;
                } else {
                    i10 = 10;
                }
                addView(imageView, j0f.d(40, 40.0f, i15, f5, 9.0f, i10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131754479, null));
        jwb.X(textView, lvb.Ji, null);
        int i16 = lvb.Fi;
        int w0 = lvb.w0(null, i16, false);
        int i17 = lvb.Hi;
        fg0 d = dvb.d(w0, lvb.w0(null, i17, false), 14.0f);
        fwb M2 = jwb.M(i16);
        fwb M3 = jwb.M(i17);
        textView.setBackground(d);
        jwb.j(textView, d, M2, M3, null);
        textView.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new w10(this, (byte) 15));
        if (ag6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        frameLayout.addView(textView, j0f.h(-2.0f, 28.0f, i3 | 16));
        x6f.a(textView);
        TextView textView2 = new TextView(context);
        this.F = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(ag6.M0(2131744453, null));
        jwb.X(textView2, lvb.Ii, null);
        fg0 d2 = dvb.d(0, lvb.w0(null, i16, false) & 452984831, 14.0f);
        fwb g = jwb.g(i16, 26);
        textView2.setBackground(d2);
        jwb.j(textView2, d2, null, g, null);
        textView2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new w10(this, (byte) 15));
        if (ag6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(textView2, j0f.i(-2.0f, 32.0f, i4 | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        x6f.a(textView2);
        dr8 dr8Var = new dr8(pl.M(4.0f), null, context, false);
        this.G = dr8Var;
        dr8Var.setIcon(2131624312);
        dr8Var.b(ag6.M0(2131743472, null), new w10(this, (byte) 15), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dr8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pl.M(1.0f);
            marginLayoutParams.topMargin = pl.M(1.0f);
            int M4 = pl.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) dr8Var.getTextView().getLayoutParams()).leftMargin = pl.M(3.0f);
            dr8Var.getChildAt(0).setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        FrameLayout frameLayout2 = this.y;
        dr8 dr8Var2 = this.G;
        if (ag6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        frameLayout2.addView(dr8Var2, j0f.h(-2.0f, 28.0f, i5 | 16));
        x6f.a(this.G);
        this.y.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        View view = this.y;
        if (ag6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView(view, j0f.d(-2, -1.0f, i6, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new dya(this, (byte) 10));
        v79 v79Var = new v79(context, (byte) 4);
        this.b = v79Var;
        rt7.i(v79Var);
        jwb.X(v79Var, lvb.G6, null);
        v79Var.setTextSize(1, 16.0f);
        v79Var.setTypeface(pl.o());
        v79Var.setLines(1);
        v79Var.setMaxLines(1);
        v79Var.setSingleLine(true);
        v79Var.setEllipsize(TextUtils.TruncateAt.END);
        v79Var.setGravity(j0f.y());
        addView(v79Var, j0f.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        jwb.X(textView3, lvb.z6, null);
        xq8.w(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(j0f.y());
        addView(textView3, j0f.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.H = imageView3;
            imageView3.setImageResource(2131232104);
            imageView3.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            jwb.s(imageView3, lvb.y6, null, PorterDuff.Mode.SRC_IN);
            int i18 = lvb.i6;
            fg0 f02 = lvb.f0(lvb.w0(null, i18, false), 1, -1);
            fwb M5 = jwb.M(i18);
            imageView3.setBackground(f02);
            jwb.j(imageView3, f02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = ag6.a0;
            if (z3) {
                i7 = 3;
            } else {
                i7 = 5;
            }
            int i19 = i7 | 16;
            if (z3) {
                f3 = 4.0f;
            } else {
                f3 = 0.0f;
            }
            if (z3) {
                f4 = 0.0f;
            } else {
                f4 = 4.0f;
            }
            addView(imageView3, j0f.d(-2, -2.0f, i19, f3, 0.0f, f4, 0.0f));
        }
        e(0);
    }

    public final boolean a() {
        byte b = this.a;
        if (b == 1) {
            return this.e.a.q;
        }
        if (b == 3) {
            if (this.h.getVisibility() != 0) {
                return false;
            }
        } else if (!this.x || this.y.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.m6));
    }

    public final void b(boolean z, boolean z2) {
        float f;
        float f2;
        byte b = this.a;
        if (b == 1) {
            this.e.a(z, z2);
            return;
        }
        int i = 4;
        float f3 = 0.0f;
        float f4 = 0.1f;
        if (b == 3) {
            ImageView imageView = this.h;
            if (z2) {
                imageView.animate().cancel();
                ViewPropertyAnimator listener = imageView.animate().setListener(new vab(this, z, (byte) 0));
                if (z) {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator alpha = listener.alpha(f3);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.1f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (z) {
                    f4 = 1.0f;
                }
                scaleX.scaleY(f4).setDuration(150L).start();
                return;
            }
            if (z) {
                i = 0;
            }
            imageView.setVisibility(i);
            if (!z) {
                imageView.setAlpha(0.0f);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                return;
            }
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        } else if (this.x) {
            FrameLayout frameLayout = this.y;
            if (z2) {
                frameLayout.animate().cancel();
                ViewPropertyAnimator listener2 = frameLayout.animate().setListener(new vab(this, z, (byte) 1));
                if (z) {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator alpha2 = listener2.alpha(f3);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.1f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f);
                if (z) {
                    f4 = 1.0f;
                }
                scaleX2.scaleY(f4).setDuration(150L).start();
                return;
            }
            if (z) {
                i = 0;
            }
            frameLayout.setVisibility(i);
            if (!z) {
                frameLayout.setAlpha(0.0f);
                frameLayout.setScaleX(0.1f);
                frameLayout.setScaleY(0.1f);
                return;
            }
            frameLayout.setAlpha(1.0f);
            frameLayout.setScaleX(1.0f);
            frameLayout.setScaleY(1.0f);
        }
    }

    public final void c(final boolean z) {
        float f;
        if (this.a == 1) {
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            float[] fArr = {f, f2};
            float f4 = 0.66f;
            if (z) {
                f3 = 0.66f;
                f4 = 1.0f;
            }
            float[] fArr2 = {f4, f3};
            ImageView imageView = this.n;
            imageView.setVisibility(0);
            ViewPropertyAnimator duration = imageView.animate().alpha(fArr[0]).scaleX(fArr2[0]).scaleY(fArr2[0]).setDuration(200L);
            j63 j63Var = hv3.a;
            duration.setInterpolator(j63Var).withEndAction(new Runnable(this) {
                public final xab b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    xab xabVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                xabVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                xabVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                xabVar.h.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(j63Var).withEndAction(new Runnable(this) {
                    public final xab b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        boolean z2 = z;
                        xab xabVar = this.b;
                        switch (b) {
                            case 0:
                                if (!z2) {
                                    xabVar.n.setVisibility(8);
                                    return;
                                }
                                return;
                            case 1:
                                if (z2) {
                                    xabVar.y.setVisibility(8);
                                    return;
                                }
                                return;
                            default:
                                if (z2) {
                                    xabVar.h.setVisibility(8);
                                    return;
                                }
                                return;
                        }
                    }
                }).start();
                return;
            }
            ImageView imageView2 = this.h;
            imageView2.setVisibility(0);
            imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(j63Var).withEndAction(new Runnable(this) {
                public final xab b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    xab xabVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                xabVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                xabVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                xabVar.h.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
        }
    }

    public final void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        int i;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        String str;
        TLRPC.Document document;
        lr5 k;
        int i2;
        String str2;
        this.f = z;
        this.r = tL_messages_stickerSet;
        this.s = z2;
        bf0 bf0Var = this.d;
        bf0Var.setVisibility(0);
        v79 v79Var = this.b;
        v79Var.setTranslationY(0.0f);
        v79Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            v79Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            bf0Var.setAlpha(0.5f);
        } else {
            v79Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            bf0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
        this.x = z4;
        int i3 = 8;
        if (z4) {
            i = 0;
        } else {
            i = 8;
        }
        this.y.setVisibility(i);
        if (!this.x) {
            i3 = 0;
        }
        this.h.setVisibility(i3);
        bf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        String str3 = "Stickers";
        if (arrayList != null && !arrayList.isEmpty()) {
            if (this.x) {
                str3 = "EmojiCount";
            }
            textView.setText(ag6.G(arrayList.size(), str3, new Object[0]));
            int i4 = 0;
            while (true) {
                if (i4 < arrayList.size()) {
                    document = arrayList.get(i4);
                    if (document != null && document.id == tL_messages_stickerSet.set.thumb_document_id) {
                        break;
                    }
                    i4++;
                } else {
                    document = null;
                    break;
                }
            }
            if (document == null) {
                document = arrayList.get(0);
            }
            TLRPC.Document document2 = document;
            rc6.e(1);
            TLObject x = ze4.x(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document2;
            }
            pnb d = nr3.d(tL_messages_stickerSet.set.thumbs, lvb.a7, 1.0f, false);
            boolean z5 = x instanceof TLRPC.Document;
            if (z5) {
                k = lr5.c(ze4.x(document2.thumbs, 90, false, null, false), document2);
            } else {
                k = lr5.k((TLRPC.PhotoSize) x, document2, tL_messages_stickerSet.set.thumb_version);
            }
            lr5 lr5Var = k;
            if (this.x) {
                i2 = 16388;
            } else {
                i2 = 1;
            }
            if (!rc6.e(i2)) {
                str2 = "_firstframe";
            } else {
                str2 = "";
            }
            String concat = "50_50".concat(str2);
            if (z5 && (e97.L2(document2, true) || e97.N4(document2))) {
                if (d != null) {
                    bf0Var.q(lr5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    bf0Var.j(lr5.b(document2), concat, lr5Var, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (e97.C4(document2)) {
                    bf0Var.setColorFilter(lvb.v3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (lr5Var != null && lr5Var.p == 1) {
                    bf0Var.o(lr5Var, concat, "tgs", d, tL_messages_stickerSet2);
                } else {
                    bf0Var.o(lr5Var, concat, "webp", d, tL_messages_stickerSet2);
                }
            }
        } else {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet2.set.emojis) {
                str3 = "EmojiCount";
            }
            textView.setText(ag6.G(0, str3, new Object[0]));
            bf0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                em.g(nic.t0).b(tL_messages_stickerSet2.set.thumb_document_id, new u87(this, (byte) 2));
            }
        }
        if (this.s) {
            if (tL_messages_stickerSet2.set.emojis) {
                str = "t.me/addemoji/";
            } else {
                str = "t.me/addstickers/";
            }
            textView.setText(str + tL_messages_stickerSet2.set.short_name);
        }
    }

    public final void e(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        int i2;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        AnimatorSet animatorSet = this.I;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.I = null;
        }
        int i4 = 0;
        dr8 dr8Var = this.G;
        if (i == 1) {
            dr8Var.b(ag6.M0(2131743472, null), new w10(this, (byte) 15), false);
        } else if (i == 2) {
            dr8Var.b(ag6.M0(2131745753, null), new w10(this, (byte) 15), false);
        }
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        dr8Var.setEnabled(z);
        if (i == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        TextView textView = this.E;
        textView.setEnabled(z2);
        if (i == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        TextView textView2 = this.F;
        textView2.setEnabled(z3);
        float f8 = 0.0f;
        float f9 = 1.0f;
        if (i != 1 && i != 2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        dr8Var.setAlpha(f);
        if (i != 1 && i != 2) {
            f2 = 0.6f;
        } else {
            f2 = 1.0f;
        }
        dr8Var.setScaleX(f2);
        if (i != 1 && i != 2) {
            f3 = 0.6f;
        } else {
            f3 = 1.0f;
        }
        dr8Var.setScaleY(f3);
        if (i != 1 && i != 2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        dr8Var.setVisibility(i2);
        if (i == 3) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        textView.setAlpha(f4);
        if (i == 3) {
            f5 = 1.0f;
        } else {
            f5 = 0.6f;
        }
        textView.setScaleX(f5);
        if (i == 3) {
            f6 = 1.0f;
        } else {
            f6 = 0.6f;
        }
        textView.setScaleY(f6);
        if (i == 3) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        if (i == 4) {
            f8 = 1.0f;
        }
        textView2.setAlpha(f8);
        if (i == 4) {
            f7 = 1.0f;
        } else {
            f7 = 0.6f;
        }
        textView2.setScaleX(f7);
        if (i != 4) {
            f9 = 0.6f;
        }
        textView2.setScaleY(f9);
        if (i != 4) {
            i4 = 8;
        }
        textView2.setVisibility(i4);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(58.0f), 1073741824);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + pl.M(26.0f);
        boolean z4 = ag6.a0;
        TextView textView3 = this.c;
        v79 v79Var = this.b;
        if (z4) {
            ((ViewGroup.MarginLayoutParams) v79Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
            return;
        }
        ((ViewGroup.MarginLayoutParams) v79Var.getLayoutParams()).rightMargin = measuredWidth;
        ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.f) {
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth() - getPaddingRight();
            if (ag6.a0) {
                i = pl.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, height, width - i, getHeight() - 1, lvb.j0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        di2 di2Var = this.e;
        if (di2Var != null && di2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(58.0f) + (this.f ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout;
        ImageView imageView;
        Drawable background = getBackground();
        Rect rect = this.w;
        if (background != null && (imageView = this.h) != null) {
            imageView.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        if (getBackground() != null && this.x && (frameLayout = this.y) != null) {
            frameLayout.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setChecked(boolean z) {
        b(z, true);
    }

    public void setDeleteAction(View.OnClickListener onClickListener) {
        int i;
        ImageView imageView = this.H;
        if (imageView != null) {
            if (onClickListener == null) {
                i = 8;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.f = z;
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.n.setOnTouchListener(onTouchListener);
    }

    public void setReorderable(boolean z) {
        c(z);
    }

    @Override
    public final void updateColors() {
    }
}
