package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class z7c extends FrameLayout implements nt7 {
    public static final int r0 = 0;
    public final FrameLayout E;
    public final View F;
    public final View G;
    public int H;
    public int I;
    public int J;
    public ValueAnimator K;
    public long L;
    public String M;
    public final ArrayList N;
    public int O;
    public o7c P;
    public d6c Q;
    public boolean R;
    public final bwb S;
    public final my0 T;
    public final ArrayList U;
    public long V;
    public Boolean W;
    public final int a;
    public float a0;
    public final long b;
    public ValueAnimator b0;
    public final boolean c;
    public boolean c0;
    public final boolean d;
    public float d0;
    public final hvb e;
    public float e0;
    public final ct1 f;
    public boolean f0;
    public boolean g0;
    public final yx8 h;
    public float h0;
    public VelocityTracker i0;
    public boolean j0;
    public ValueAnimator k0;
    public final TextPaint l0;
    public final HashMap m0;
    public final ImageView n;
    public final TextPaint n0;
    public final TextPaint o0;
    public final TextPaint p0;
    public final TextPaint q0;
    public final td9 r;
    public final u7c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public z7c(Activity activity, int i, long j, hvb hvbVar, final ct1 ct1Var) {
        super(activity);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        String M0;
        TLRPC.Chat chat;
        TLRPC.User user;
        this.x = new Paint();
        this.H = -1;
        this.J = pl.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setTypeface(pl.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(pl.M(16.0f));
        textPaint2.setTypeface(pl.o());
        textPaint3.setTextSize(pl.M(13.0f));
        textPaint4.setTextSize(pl.M(15.0f));
        io9.o(textPaint5, pl.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = hvbVar;
        this.f = ct1Var;
        TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = ne2.p0(M02);
        this.c = p0;
        if (j == nic.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        yx8 yx8Var = new yx8(activity, (byte) 19);
        this.h = yx8Var;
        yx8Var.setElevation(pl.M(9.0f));
        yx8Var.setOutlineProvider(new gj((byte) 19));
        yx8Var.setClipToOutline(true);
        yx8Var.setOnTouchListener(new jyb((byte) 2));
        addView(yx8Var, j0f.e(288, -1, 53));
        int i3 = pl.m;
        kh7 s1 = kh7.s1(i);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(20.0f));
        pc0 pc0Var = new pc0((hvb) null);
        if (z) {
            pc0Var.f(1);
            pc0Var.p = 0.75f;
            bf0Var.setImageDrawable(pc0Var);
            String M03 = ag6.M0(2131745573, null);
            i2 = i3;
            M0 = ag6.G(s1.F1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M03;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (M02 != null) {
                    chat = s1.M0(Long.valueOf(M02.linked_monoforum_id));
                } else {
                    chat = null;
                }
                chat = chat == null ? M02 : chat;
                if (chat == null) {
                    str = "";
                } else {
                    pc0Var.p(chat);
                    bf0Var.g(chat, pc0Var);
                    str = chat.title;
                }
                M0 = ag6.M0(2131743579, null);
            } else if (M02 != null) {
                pc0Var.p(M02);
                bf0Var.g(M02, pc0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                if (i4 > 0) {
                    M0 = ag6.H(',', "Members", i4);
                } else {
                    M0 = ag6.M0(2131743592, null);
                }
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 == null) {
                    str = "";
                } else {
                    pc0Var.q(X1);
                    bf0Var.g(X1, pc0Var);
                    str = bjc.r(X1);
                }
                M0 = ag6.M0(2131743592, null);
            }
        }
        qfb qfbVar = new qfb(activity);
        int i5 = lvb.G6;
        boolean z4 = z2;
        boolean z5 = z3;
        qfbVar.setBackground(lvb.Y(lvb.p1(0.06f, lvb.v0(i5, hvbVar)), 24, 24));
        qfbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ct1 ct1Var2 = ct1Var;
                switch (b) {
                    case 0:
                        bw1 bw1Var = ct1Var2.a;
                        bw1Var.n0.d();
                        if (bw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", bw1Var.getUserConfig().e());
                            bw1Var.presentFragment(new pq6(bundle, null));
                            return;
                        }
                        boolean p02 = ne2.p0(bw1Var.e);
                        TLRPC.Chat chat2 = bw1Var.e;
                        if (p02) {
                            bw1Var.presentFragment(ProfileActivity.Q2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            bw1Var.presentFragment(ProfileActivity.Q2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = bw1Var.f;
                            if (user2 != null) {
                                bw1Var.presentFragment(ProfileActivity.Q2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        bw1 bw1Var2 = ct1Var2.a;
                        s7 s7Var = bw1Var2.j0;
                        if (s7Var != null && bw1Var2.n0 != null) {
                            s7Var.z();
                            p7 p7Var = s7Var.R;
                            if (p7Var != null) {
                                p7Var.f2();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = bw1Var2.j0.getPopupLayout();
                            ny5 L = ny5.L(bw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof k8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof b8) {
                                        b8 b8Var = (b8) childAt;
                                        CharSequence text = b8Var.getTextView().getText();
                                        if (b8Var.getIconResId() == 0) {
                                            drawable = b8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((b8Var.getTag() instanceof Integer) && ((Integer) b8Var.getTag()).intValue() == 29) {
                                            drawable2 = new u89(2131623944, pl.M(24.0f), pl.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        q7 q7Var = bw1Var2.t1;
                                        if (q7Var != null && b8Var == q7Var.j) {
                                            if (bw1Var2.getMessagesController().p2(bw1Var2.l6, bw1Var2.c(), null)) {
                                                L.b(b8Var.getIconResId(), text, new ho1(bw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(b8Var.getIconResId(), text, new kk1(bw1Var2, L, (byte) 9), false);
                                            }
                                        } else if (b8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) b8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(b8Var.getIconResId(), drawable3, text, null, lvb.F8, lvb.E8, new wm1(bw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof u89) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.G;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof b8) {
                                                    b8 b8Var2 = (b8) childAt2;
                                                    if (b8Var2.getImageView() instanceof x89) {
                                                        x89 x89Var = (x89) b8Var2.getImageView();
                                                        x89Var.setAnimation((u89) drawable3);
                                                        x89Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(b8Var.getIconResId(), drawable2, text, null, lvb.F8, lvb.E8, new bp1(b8Var, (byte) 1));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        yx8Var.addView(qfbVar, j0f.f(48.0f, -1, 51, pl.M(6.0f), i2 - pl.M(1.0f), pl.M(52.0f), 0));
        qfbVar.addView(bf0Var, j0f.f(40.0f, 40, 51, pl.M(6.0f), pl.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        int v0 = lvb.v0(i5, hvbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        imageView.setBackground(lvb.f0(lvb.p1(0.06f, lvb.v0(i5, hvbVar)), 1, -1));
        imageView.setContentDescription(ag6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ct1 ct1Var2 = ct1Var;
                switch (b) {
                    case 0:
                        bw1 bw1Var = ct1Var2.a;
                        bw1Var.n0.d();
                        if (bw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", bw1Var.getUserConfig().e());
                            bw1Var.presentFragment(new pq6(bundle, null));
                            return;
                        }
                        boolean p02 = ne2.p0(bw1Var.e);
                        TLRPC.Chat chat2 = bw1Var.e;
                        if (p02) {
                            bw1Var.presentFragment(ProfileActivity.Q2(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            bw1Var.presentFragment(ProfileActivity.Q2(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = bw1Var.f;
                            if (user2 != null) {
                                bw1Var.presentFragment(ProfileActivity.Q2(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        bw1 bw1Var2 = ct1Var2.a;
                        s7 s7Var = bw1Var2.j0;
                        if (s7Var != null && bw1Var2.n0 != null) {
                            s7Var.z();
                            p7 p7Var = s7Var.R;
                            if (p7Var != null) {
                                p7Var.f2();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = bw1Var2.j0.getPopupLayout();
                            ny5 L = ny5.L(bw1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof k8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof b8) {
                                        b8 b8Var = (b8) childAt;
                                        CharSequence text = b8Var.getTextView().getText();
                                        if (b8Var.getIconResId() == 0) {
                                            drawable = b8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((b8Var.getTag() instanceof Integer) && ((Integer) b8Var.getTag()).intValue() == 29) {
                                            drawable2 = new u89(2131623944, pl.M(24.0f), pl.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        q7 q7Var = bw1Var2.t1;
                                        if (q7Var != null && b8Var == q7Var.j) {
                                            if (bw1Var2.getMessagesController().p2(bw1Var2.l6, bw1Var2.c(), null)) {
                                                L.b(b8Var.getIconResId(), text, new ho1(bw1Var2, (byte) 9), false);
                                            } else {
                                                L.b(b8Var.getIconResId(), text, new kk1(bw1Var2, L, (byte) 9), false);
                                            }
                                        } else if (b8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) b8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(b8Var.getIconResId(), drawable3, text, null, lvb.F8, lvb.E8, new wm1(bw1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof u89) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.G;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof b8) {
                                                    b8 b8Var2 = (b8) childAt2;
                                                    if (b8Var2.getImageView() instanceof x89) {
                                                        x89 x89Var = (x89) b8Var2.getImageView();
                                                        x89Var.setAnimation((u89) drawable3);
                                                        x89Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(b8Var.getIconResId(), drawable2, text, null, lvb.F8, lvb.E8, new bp1(b8Var, (byte) 1));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        yx8Var.addView(imageView, j0f.f(40.0f, 40, 53, 0, pl.M(3.0f) + i2, pl.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(lvb.v0(i5, hvbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        qfbVar.addView(textView, j0f.f(-2.0f, -1, 51, pl.M(58.0f), pl.M(7.0f), pl.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = lvb.y6;
        textView2.setTextColor(lvb.v0(i6, hvbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        qfbVar.addView(textView2, j0f.f(-2.0f, -1, 51, pl.M(58.0f), pl.M(26.0f), pl.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pl.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new s7c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232510);
        imageView2.setColorFilter(new PorterDuffColorFilter(lvb.v0(i6, hvbVar), mode));
        frameLayout.addView(imageView2, j0f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(ag6.M0(2131745508, null));
        editText.setHintTextColor(lvb.v0(i6, hvbVar));
        editText.setTextColor(lvb.v0(i5, hvbVar));
        editText.addTextChangedListener(new am6(this, (byte) 20));
        frameLayout.addView(editText, j0f.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        yx8Var.addView(frameLayout, j0f.f(48.0f, -1, 51, pl.M(12.0f) - M, (pl.M(56.0f) + i2) - M, pl.M(8.0f) - M, 0));
        td9 td9Var = new td9(activity, hvbVar);
        this.r = td9Var;
        td9Var.setLayoutManager(new g96());
        td9Var.setPadding(0, pl.M(4.0f), 0, pl.M(8.0f));
        td9Var.setClipToPadding(false);
        td9Var.setVerticalScrollBarEnabled(false);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        j63 j63Var = j63.h;
        yd3Var.i = j63Var;
        yd3Var.n(350L);
        yd3Var.d = (short) 160;
        td9Var.setItemAnimator(yd3Var);
        td9Var.setSelectorRadius(pl.M(16.0f));
        td9Var.setSelectorDrawableColor(lvb.p1(0.06f, lvb.v0(i5, hvbVar)));
        u7c u7cVar = new u7c(this);
        this.s = u7cVar;
        td9Var.setAdapter(u7cVar);
        td9Var.setOnItemClickListener(new l0(this, ct1Var, (byte) 22));
        td9Var.setOnItemLongClickListener((jd9) new q3a(this, ct1Var, (byte) 16));
        td9Var.j(new t7c(this, i, j));
        yx8Var.addView(td9Var, j0f.f(-1.0f, -1, 119, pl.M(8.0f), pl.M(100.0f) + i2, pl.M(8.0f), 0));
        bwb bwbVar = new bwb(activity, hvbVar, (byte) 13);
        this.S = bwbVar;
        bwbVar.setLayoutManager(new g96(0, false));
        bwbVar.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
        bwbVar.setClipToPadding(false);
        bwbVar.setHorizontalScrollBarEnabled(false);
        bwbVar.setOverScrollMode(2);
        yd3 yd3Var2 = new yd3();
        yd3Var2.m = false;
        yd3Var2.C = false;
        yd3Var2.o(j63Var);
        yd3Var2.n(320L);
        bwbVar.setItemAnimator(yd3Var2);
        my0 my0Var = new my0(this, (byte) 11);
        this.T = my0Var;
        bwbVar.setAdapter(my0Var);
        bwbVar.setOnItemClickListener(new la9(this, (byte) 26));
        bwbVar.setVisibility(8);
        yx8Var.addView(bwbVar, j0f.f(36.0f, -1, 51, 0, pl.M(100.0f) + i2, 0, 0));
        int i7 = lvb.d6;
        int v02 = lvb.v0(i7, hvbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v02, mo2.o(v02, 0)}));
        yx8Var.addView(view, j0f.f(pl.M(16.0f), -1, 51, 0, pl.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{v02, mo2.o(v02, 0)}));
        yx8Var.addView(view2, j0f.e(-1, 24, 87));
        this.F = view;
        o();
        if (j > 0) {
            user = kh7.s1(i).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((M02 != null && ne2.w(15, M02)) || bjc.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(pl.M(25.0f));
            gradientDrawable.setColor(mo2.o(v02, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(pl.M(2.0f));
            frameLayout2.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(pl.o());
            int i8 = lvb.Ji;
            textView3.setTextColor(lvb.v0(i8, hvbVar));
            textView3.setText(ag6.M0(2131747994, null));
            textView3.setGravity(17);
            textView3.setPadding(pl.M(20.0f), 0, pl.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(pl.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231182).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(lvb.v0(i8, hvbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(lvb.b0(pl.M(22.0f), lvb.v0(lvb.Fi, hvbVar)));
            x6f.a(textView3);
            textView3.setOnClickListener(new npb(this, ct1Var, (byte) 5));
            frameLayout2.addView(textView3, j0f.c(44.0f, -2));
            yx8Var.addView(frameLayout2, j0f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        yx8Var.setBackgroundColor(lvb.v0(i7, hvbVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.J + this.I;
    }

    private void setTagsShown(boolean z) {
        float f;
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        float f2 = this.a0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.b0 = ofFloat;
        ofFloat.addUpdateListener(new m7c(this, (byte) 1));
        this.b0.addListener(new r7c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(j63.h);
        this.b0.start();
    }

    public final void a(float f, float f2) {
        long j;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new m7c(this, (byte) 2));
        this.K.addListener(new r7c(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > pl.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.K.setDuration(j);
        this.K.setInterpolator(j63.h);
        this.K.start();
    }

    public final void b(float f) {
        bwb bwbVar = this.S;
        int childCount = bwbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bwbVar.getChildAt(i);
            float T1 = pl.T1(0.6f, 1.0f, f);
            childAt.setScaleX(T1);
            childAt.setScaleY(T1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        o7c o7cVar = this.P;
        if (o7cVar != null) {
            pl.r(o7cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        pl.v1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.v5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == rt7.j3) {
            if (this.d) {
                n();
            }
        } else if (i == rt7.n4) {
            pl.e0(this.r, new zm0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = lvb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        ct1 ct1Var = this.f;
        if (ct1Var != null && this.y > 0.0f) {
            ct1Var.a.A6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        int i = 0;
        this.c0 = false;
        if (this.y <= 0.0f) {
            i = 8;
        }
        setVisibility(i);
        return dispatchTouchEvent;
    }

    public final TLObject e(v7c v7cVar) {
        long n;
        kh7 s1 = kh7.s1(this.a);
        d0a d0aVar = v7cVar.b;
        if (d0aVar != null) {
            n = d0aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = v7cVar.a;
            if (tL_forumTopic != null && this.c) {
                n = uh3.n(tL_forumTopic.from_id);
            } else {
                return null;
            }
        }
        if (n >= 0) {
            return s1.X1(Long.valueOf(n));
        }
        return s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        kh7 s1 = kh7.s1(i);
        if (j == nic.h(i).e()) {
            return ag6.M0(2131748046, null);
        }
        if (j == 2666000) {
            return ag6.M0(2131754237, null);
        }
        if (j >= 0) {
            return bjc.r(s1.X1(Long.valueOf(j)));
        }
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        if (M0 != null) {
            return M0.title;
        }
        return "";
    }

    public final boolean g() {
        if (!this.d && !this.c && this.b < 0) {
            return true;
        }
        return false;
    }

    public int getContentWidth() {
        return this.J;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        if (this.V == 0 && this.W == null) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (!this.d && !this.c) {
            if (!TextUtils.isEmpty(this.M) || h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        if (this.P == null && this.O == 0 && !this.R && i()) {
            String str = this.M;
            long j = this.V;
            Boolean bool = this.W;
            e6c e6cVar = kh7.s1(this.a).j4;
            long j2 = -this.b;
            d6c d6cVar = this.Q;
            p7c p7cVar = new p7c(this, str, j, bool);
            e6cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = e6cVar.getMessagesController().j1(-j2);
            Long l = null;
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            if (j != 0) {
                l = Long.valueOf(j);
            }
            tL_messages_getForumTopics.icon_emoji_id = l;
            tL_messages_getForumTopics.closed = bool;
            if (d6cVar != null) {
                tL_messages_getForumTopics.offset_date = d6cVar.a;
                tL_messages_getForumTopics.offset_id = d6cVar.b;
                tL_messages_getForumTopics.offset_topic = d6cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = e6cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new gd7(e6cVar, j2, p7cVar, (byte) 19));
        }
    }

    public final boolean k(v7c v7cVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = v7cVar.a;
            if (tL_forumTopic != null) {
                long j = this.V;
                if (j == 0 || tL_forumTopic.icon_emoji_id == j) {
                    Boolean bool = this.W;
                    if (bool != null && tL_forumTopic.closed != bool.booleanValue()) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void l(boolean z) {
        long j;
        c();
        this.N.clear();
        this.Q = null;
        this.R = false;
        if (!i()) {
            return;
        }
        o7c o7cVar = new o7c(this, (byte) 0);
        this.P = o7cVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        pl.f3(o7cVar, j);
    }

    public final boolean m(v7c v7cVar) {
        String str;
        d0a d0aVar = v7cVar.b;
        String str2 = "";
        if (d0aVar != null) {
            String f = f(d0aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(v7cVar);
            if (e instanceof TLRPC.User) {
                str2 = bjc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = v7cVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.M);
    }

    public final void n() {
        boolean z;
        float f;
        boolean z2;
        ArrayList l;
        boolean z3;
        String str;
        String str2;
        String str3;
        float f2;
        ArrayList arrayList;
        boolean z4;
        int visibility = getVisibility();
        u7c u7cVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && u7cVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = u7cVar.c;
        String str4 = u7cVar.d;
        z7c z7cVar = u7cVar.e;
        long j = z7cVar.b;
        int i = z7cVar.a;
        String str5 = z7cVar.M;
        boolean z5 = z7cVar.d;
        if (TextUtils.equals(str4, str5) && z7cVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        u7cVar.d = z7cVar.M;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            l = null;
        } else {
            f = 0.0f;
            z2 = z;
            l = kh7.s1(i).j4.l(-j);
        }
        if (!z5) {
            my0 my0Var = z7cVar.T;
            ArrayList arrayList4 = z7cVar.U;
            if (z7cVar.g()) {
                f2 = f;
                arrayList = (ArrayList) kh7.s1(i).j4.f.f(-j);
            } else {
                f2 = f;
                arrayList = null;
            }
            ArrayList arrayList5 = new ArrayList();
            z3 = z5;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    long longValue = ((Long) obj).longValue();
                    if (longValue != 0) {
                        ArrayList arrayList6 = arrayList;
                        ?? obj2 = new Object();
                        obj2.a = longValue;
                        arrayList5.add(obj2);
                        arrayList = arrayList6;
                    }
                }
            }
            if (z7cVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && z7cVar.h()) {
                z7cVar.V = 0L;
                str = null;
                z7cVar.W = null;
                z7cVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && z7cVar.a0 > f2) {
                ja jaVar = new ja(arrayList7, arrayList5);
                z4 = true;
                j48.a(jaVar, true).c(my0Var);
            } else {
                z4 = true;
                my0Var.f();
            }
            z7cVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(z7cVar.M) && !z7cVar.h()) {
            arrayList2.add(new v7c(z7cVar));
        }
        if (z3) {
            ArrayList arrayList8 = kh7.s1(i).F1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                v7c v7cVar = new v7c(z7cVar);
                v7cVar.b = (d0a) obj4;
                if (!TextUtils.isEmpty(z7cVar.M) && !z7cVar.m(v7cVar)) {
                    TLObject e = z7cVar.e(v7cVar);
                    if (e instanceof TLRPC.User) {
                        str3 = bjc.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = ne2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(z7cVar.M)) {
                    }
                }
                arrayList2.add(v7cVar);
            }
            u7cVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (l != null) {
                int size3 = l.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = l.get(i5);
                    i5++;
                    v7c v7cVar2 = new v7c(z7cVar);
                    v7cVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(z7cVar.M) && !z7cVar.m(v7cVar2)) {
                        TLObject e2 = z7cVar.e(v7cVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = bjc.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = ne2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(z7cVar.M)) {
                        }
                    }
                    if (z7cVar.k(v7cVar2)) {
                        arrayList2.add(v7cVar2);
                        hashSet.add(Long.valueOf(v7cVar2.a()));
                    }
                }
            }
            if (z7cVar.i()) {
                ArrayList arrayList9 = z7cVar.N;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    v7c v7cVar3 = new v7c(z7cVar);
                    v7cVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (z7cVar.k(v7cVar3) && hashSet.add(Long.valueOf(v7cVar3.a()))) {
                        arrayList2.add(v7cVar3);
                    }
                }
            }
            u7cVar.E(arrayList3, z7);
        }
        this.r.post(new o7c(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 != null && (view = this.G) != null) {
            td9 td9Var = this.r;
            view2.setAlpha(Utilities.i(td9Var.computeVerticalScrollOffset() / pl.M(16.0f), 1.0f, 0.0f));
            if (this.E != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((td9Var.computeVerticalScrollRange() - td9Var.computeVerticalScrollOffset()) - td9Var.computeVerticalScrollExtent()) / pl.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        rt7.f(i).a(this, rt7.v5);
        rt7.f(i).a(this, 2);
        rt7.f(i).a(this, rt7.j3);
        rt7.e().a(this, rt7.n4);
        if (g()) {
            e6c e6cVar = kh7.s1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = e6cVar.n;
            long j2 = -j;
            if (!e6cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - e6cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = e6cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                e6cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new vw2(e6cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        rt7.f(i).n(this, rt7.v5);
        rt7.f(i).n(this, 2);
        rt7.f(i).n(this, rt7.j3);
        rt7.e().n(this, rt7.n4);
        c();
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
            this.f0 = false;
            this.g0 = true;
            this.h0 = this.y;
            VelocityTracker velocityTracker = this.i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.i0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.g0) {
            VelocityTracker velocityTracker2 = this.i0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.d0;
            float y = motionEvent.getY() - this.e0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.f0 = true;
                this.d0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        WeakHashMap weakHashMap = zoc.a;
        tad a = soc.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.H) {
            this.H = i5;
            td9 td9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = pl.M(8.0f) + i5;
                view.getLayoutParams().height = pl.M(64.0f) + i5;
                td9Var.setPadding(0, pl.M(4.0f), 0, pl.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = pl.M(24.0f) + i5;
                td9Var.setPadding(0, pl.M(4.0f), 0, pl.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        bw1 bw1Var;
        s7 o7;
        a aVar;
        WeakHashMap weakHashMap = zoc.a;
        tad a = soc.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = pl.I0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.I;
        yx8 yx8Var = this.h;
        if (i3 != i5) {
            this.I = i3;
            yx8Var.getLayoutParams().width = getPanelWidth();
            yx8Var.setPadding(0, 0, i3, 0);
            yx8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        ct1 ct1Var = this.f;
        if (ct1Var != null && (o7 = (bw1Var = ct1Var.a).o7()) != null) {
            aVar = ((e) bw1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((o7.getWidth() / 2.0f) + (o7.getX() + ((View) o7.getParent()).getX()))) + pl.M(31.0f));
        }
        int max = Math.max(pl.M(200.0f), Math.min(pl.M(288.0f), (size - this.I) - i4));
        if (max != this.J) {
            this.J = max;
            yx8Var.getLayoutParams().width = getPanelWidth();
            yx8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7c.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentTopic(long j) {
        this.L = j;
        this.s.f();
    }

    public void setMenuAvailable(boolean z) {
        int i;
        ImageView imageView = this.n;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public void setProgress(float f) {
        boolean z;
        int i = 0;
        if (this.y <= 0.0f && f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.y = Utilities.l(f);
        if (z && this.S != null) {
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.j0 && this.b0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.k0 = ofFloat;
                ofFloat.addUpdateListener(new m7c(this, (byte) 0));
                this.k0.addListener(new r7c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(j63.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        ct1 ct1Var = this.f;
        if (ct1Var != null) {
            ct1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= pl.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            pl.v1(this.w);
        }
    }
}
