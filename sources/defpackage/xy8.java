package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xy8 extends e implements f38, h6b {
    public int A0;
    public int B0;
    public final kk7 C0;
    public TLRPC.MessageMedia D0;
    public boolean E0;
    public boolean F0;
    public int H;
    public CharSequence I;
    public Editable J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public final byte R;
    public int S;
    public boolean T;
    public izb U;
    public p94 V;
    public sa6 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public vy8 b;
    public int b0;
    public b9c c;
    public boolean c0;
    public di6 d;
    public int d0;
    public f11 e;
    public boolean e0;
    public final yx1 f;
    public az8 f0;
    public final boolean g0;
    public xs5 h;
    public final boolean h0;
    public wy8 i0;
    public boolean j0;
    public int k0;
    public int l0;
    public int m0;
    public final int n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int[] r;
    public int r0;
    public int s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final CharSequence[] w;
    public int w0;
    public final boolean[] x;
    public int x0;
    public int y;
    public int y0;
    public int z0;

    public xy8(yx1 yx1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = cn.M(3.0f);
        this.k0 = -1;
        this.C0 = new kk7(this, (byte) 9);
        this.h0 = true;
        int f = getMessagesController().r4.M3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = yx1Var;
        this.g0 = hwc.h(k5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public static a l0(xy8 xy8Var) {
        return xy8Var.actionBar;
    }

    public static a m0(xy8 xy8Var) {
        return xy8Var.actionBar;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        int i3;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(cn.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = u24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable O5 = fi7.O5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = O5;
            fi7.b(O5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i4 = 0;
            while (true) {
                i2 = this.H;
                todoList = tL_messageMediaToDo.todo;
                if (i4 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = todoList.list.get(i4).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i4] = spannableStringBuilder2;
                CharSequence m2 = u24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i4] = m2;
                Spannable O52 = fi7.O5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i4] = O52;
                fi7.b(O52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i4] = tL_messageMediaToDo.todo.list.get(i4).id;
                this.s = Math.max(this.s, this.r[i4]);
                i4++;
            }
            this.N = todoList.others_can_complete;
            this.L = todoList.others_can_append;
            if (this.M) {
                this.H = i2 + 1;
                D0();
                this.j0 = true;
                int i5 = this.r0;
                if (i < 0) {
                    i3 = this.H - 1;
                } else {
                    i3 = i;
                }
                this.k0 = i5 + i3;
            }
        }
    }

    public final void B0(int i, View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (view instanceof az8) {
            az8 az8Var = (az8) view;
            int i9 = this.m0;
            boolean z = this.h0;
            if (i == i9) {
                if (z) {
                    i5 = getMessagesController().r4.W2.f();
                } else {
                    i5 = 255;
                }
                CharSequence charSequence = this.I;
                if (charSequence != null) {
                    i8 = charSequence.length();
                } else {
                    i8 = 0;
                }
                i4 = i5 - i8;
            } else if (i == this.n0) {
                Editable editable = this.J;
                if (editable != null) {
                    i6 = editable.length();
                } else {
                    i6 = 0;
                }
                i5 = 200;
                i4 = 200 - i6;
            } else {
                int i10 = this.r0;
                if (i >= i10 && i < this.H + i10) {
                    int i11 = i - i10;
                    if (z) {
                        i2 = getMessagesController().r4.X2.f();
                    } else {
                        i2 = 100;
                    }
                    CharSequence charSequence2 = this.w[i11];
                    if (charSequence2 != null) {
                        i3 = charSequence2.length();
                    } else {
                        i3 = 0;
                    }
                    i4 = i2 - i3;
                    i5 = i2;
                } else {
                    return;
                }
            }
            float f = i5;
            if (i4 <= f - (0.7f * f)) {
                az8Var.setText2(String.format("%d", Integer.valueOf(i4)));
                p5b textView2 = az8Var.getTextView2();
                if (i4 < 0) {
                    i7 = l8c.j7;
                } else {
                    i7 = l8c.u6;
                }
                n9c.W(textView2, i7, null);
                textView2.setTag(Integer.valueOf(i7));
                return;
            }
            az8Var.setText2("");
        }
    }

    public final void C0(int i) {
        boolean z;
        az8 az8Var;
        if (this.g0) {
            if (i == 1) {
                p94 p94Var = this.V;
                if (p94Var != null && p94Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                p94 p94Var2 = this.V;
                if (p94Var2 != null && p94Var2.g1 != hwc.w0) {
                    this.e.removeView(p94Var2);
                    p94Var2 = null;
                    this.V = null;
                }
                if (p94Var2 == null) {
                    p94 p94Var3 = new p94(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                    this.V = p94Var3;
                    p94Var3.z2 = false;
                    p94Var3.Y0 = false;
                    p94Var3.setVisibility(8);
                    if (cn.S1()) {
                        this.V.setForseMultiwindowLayout(true);
                    }
                    this.V.setDelegate(new ry8(this));
                    this.e.addView(this.V);
                }
                this.V.setVisibility(0);
                this.T = true;
                p94 p94Var4 = this.V;
                if (this.a0 <= 0) {
                    if (cn.S1()) {
                        this.a0 = cn.M(150.0f);
                    } else {
                        this.a0 = pq7.e1().getInt("kbd_height", cn.M(200.0f));
                    }
                }
                int i2 = this.b0;
                if (i2 <= 0) {
                    if (cn.S1()) {
                        i2 = cn.M(150.0f);
                        this.b0 = i2;
                    } else {
                        i2 = pq7.e1().getInt("kbd_height_land3", cn.M(200.0f));
                        this.b0 = i2;
                    }
                }
                Point point = cn.q;
                if (point.x <= point.y) {
                    i2 = this.a0;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p94Var4.getLayoutParams();
                layoutParams.height = i2;
                p94Var4.setLayoutParams(layoutParams);
                if (!cn.E && !cn.S1() && (az8Var = this.f0) != null) {
                    cn.x1(az8Var.getEditField());
                }
                this.Z = i2;
                this.W.a();
                this.e.requestLayout();
                o22 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(m22.d, true);
                }
                if (!z && !this.c0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
                    ofFloat.addUpdateListener(new oy8(this, (byte) 0));
                    ofFloat.addListener(new qy8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            o22 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(m22.e, true);
            }
            p94 p94Var5 = this.V;
            if (p94Var5 != null) {
                this.T = false;
                this.F0 = false;
                if (cn.D || cn.E) {
                    p94Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Z = 0;
            }
            this.W.a();
            this.e.requestLayout();
        }
    }

    public final void D0() {
        this.l0 = -1;
        this.m0 = -1;
        this.p0 = -1;
        this.q0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.x0 = -1;
        this.A0 = -1;
        this.u0 = -1;
        int i = 0;
        this.B0 = 0;
        boolean z = this.h0;
        if (!z || !this.M) {
            this.l0 = 0;
            this.m0 = 1;
            this.p0 = 2;
            this.B0 = 4;
            this.q0 = 3;
            i = 4;
        }
        int i2 = this.H;
        if (i2 != 0) {
            this.r0 = i;
            i += i2;
            this.B0 = i;
        }
        if (i2 != this.w.length) {
            int i3 = i + 1;
            this.B0 = i3;
            this.s0 = i;
            i = i3;
        }
        int i4 = i + 1;
        this.B0 = i4;
        this.t0 = i;
        if (!z || !this.M) {
            int i5 = i + 2;
            this.B0 = i5;
            this.u0 = i4;
            if (z) {
                int i6 = i + 3;
                this.B0 = i6;
                this.z0 = i5;
                if (this.N) {
                    this.B0 = i + 4;
                    this.y0 = i6;
                    return;
                }
                return;
            }
            TLRPC.Chat chat = this.f.e;
            if (!hh2.T(chat) || chat.megagroup) {
                int i7 = this.B0;
                this.B0 = i7 + 1;
                this.v0 = i7;
            }
            byte b = this.R;
            if (b != 1) {
                int i8 = this.B0;
                this.B0 = i8 + 1;
                this.w0 = i8;
            }
            if (b == 0) {
                int i9 = this.B0;
                this.B0 = i9 + 1;
                this.x0 = i9;
            }
            int i10 = this.B0;
            int i11 = i10 + 1;
            this.B0 = i11;
            this.A0 = i10;
            if (this.P) {
                this.n0 = i11;
                this.B0 = i10 + 3;
                this.o0 = i10 + 2;
            }
        }
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.g0) {
            if (i > cn.M(50.0f) && this.c0 && !cn.E && !cn.S1()) {
                if (z) {
                    this.b0 = i;
                    pq7.e1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    pq7.e1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                if (z) {
                    i2 = this.b0;
                } else {
                    i2 = this.a0;
                }
                if (this.F0) {
                    i2 += cn.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = cn.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.E0 != this.F0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.V.setLayoutParams(layoutParams);
                    this.Z = layoutParams.height;
                    this.W.a();
                    this.e.requestLayout();
                    boolean z4 = this.E0;
                    if (z4 != this.F0) {
                        if (z4) {
                            M = -cn.M(120.0f);
                        } else {
                            M = cn.M(120.0f);
                        }
                        p0(M);
                    }
                    this.E0 = this.F0;
                }
            }
            if (this.d0 != i || this.e0 != z) {
                this.d0 = i;
                this.e0 = z;
                boolean z5 = this.c0;
                az8 az8Var = this.f0;
                if (az8Var != null) {
                    if (az8Var.getEditField().isFocused() && this.W.c() && i > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.c0 = z2;
                } else {
                    this.c0 = false;
                    z2 = false;
                }
                if (z2 && this.T) {
                    C0(0);
                }
                if (this.Z != 0 && !(z3 = this.c0) && z3 != z5 && !this.T) {
                    this.Z = 0;
                    this.W.a();
                    this.e.requestLayout();
                }
                if (this.c0 && this.X) {
                    this.X = false;
                    cn.r(this.C0);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.Ei));
        hashSet.add(Integer.valueOf(l8c.B6));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        String upperCase;
        int i;
        int i2;
        n9c.h(l8c.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i3 = l8c.A6;
        n9c.l(aVar, 1, i3, getResourceProvider());
        n9c.b(this.actionBar, i3, getResourceProvider(), true);
        n9c.l(this.actionBar, 3, l8c.t8, getResourceProvider());
        n9c.l(this.actionBar, 5, i3, getResourceProvider());
        this.actionBar.setBackButtonImage(2131231249);
        boolean z = this.h0;
        if (z) {
            a aVar2 = this.actionBar;
            if (this.M) {
                i2 = 2131743550;
            } else {
                i2 = 2131743518;
            }
            aVar2.setTitle(xo6.M0(i2, null));
        } else {
            a aVar3 = this.actionBar;
            if (this.R == 1) {
                aVar3.setTitle(xo6.M0(2131747895, null));
            } else {
                aVar3.setTitle(xo6.M0(2131747896, null));
            }
        }
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new py8(this));
        s6 y = this.actionBar.y();
        if (z) {
            if (this.M) {
                i = 2131743551;
            } else {
                i = 2131743519;
            }
            upperCase = xo6.M0(i, null);
        } else {
            upperCase = xo6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        this.b = new vy8(this, context);
        f11 f11Var = new f11(this, context, (byte) 4);
        this.e = f11Var;
        f11Var.setDelegate(this);
        f11 f11Var2 = this.e;
        this.fragmentView = f11Var2;
        n9c.h(l8c.U6, null, f11Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new b9c(context, null, (byte) 10);
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.c.setItemAnimator(th3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((th3) this.c.getItemAnimator()).C = false;
        di6 di6Var = new di6(1, false);
        this.d = di6Var;
        this.c.setLayoutManager(di6Var);
        new m76(new k40(this, (byte) 5)).h(this.c);
        frameLayout.addView(this.c, mgf.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new ep4(this, (byte) 22));
        this.c.setOnScrollListener(new lk7(this, (byte) 5));
        xs5 xs5Var = new xs5(context, 4);
        this.h = xs5Var;
        xs5Var.setText(xo6.M0(2131746716, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, mgf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            j38.e().b(this, j38.r4);
            izb izbVar = new izb(context, this.currentAccount, null, this.resourceProvider);
            this.U = izbVar;
            izbVar.H = true;
            izbVar.I = true;
            izbVar.setHorizontalPadding(cn.M(24.0f));
            frameLayout.addView(this.U, mgf.e(-2, 160, 51));
        }
        this.W = new sa6(this.e, false, null);
        r0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            p94 p94Var = this.V;
            if (p94Var != null) {
                p94Var.T.n1();
            }
            az8 az8Var = this.f0;
            if (az8Var != null) {
                int currentTextColor = az8Var.getEditField().getCurrentTextColor();
                this.f0.getEditField().setTextColor(-1);
                this.f0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        if (this.k0 < 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            int v0 = l8c.v0(null, l8c.X5, false);
            if (this.actionBar.D()) {
                v0 = l8c.v0(null, l8c.q8, false);
            }
            if (or2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void o0() {
        int i;
        izb izbVar = this.U;
        if (izbVar != null) {
            izbVar.setDelegate(null);
            this.U.f();
        }
        int i2 = this.H;
        this.x[i2] = false;
        int i3 = i2 + 1;
        this.H = i3;
        if (this.r != null) {
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int[] iArr2 = this.r;
                if (i4 < iArr2.length) {
                    i = iArr2[i4];
                } else {
                    i = this.s + 1;
                    this.s = i;
                }
                iArr[i4] = i;
            }
            this.r = iArr;
        }
        if (this.H == this.w.length) {
            this.b.s(this.s0);
        }
        this.b.i(this.s0);
        D0();
        this.j0 = false;
        this.k0 = (this.r0 + this.H) - 1;
        this.b.g(this.t0);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.T) {
            if (z) {
                t0(true);
                return false;
            }
            return false;
        }
        return q0(z);
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        if (this.j0 && this.k0 >= 0) {
            int i = 0;
            while (true) {
                if (i < this.c.getChildCount()) {
                    view = this.c.getChildAt(i);
                    this.c.getClass();
                    if (RecyclerView.U(view) == this.k0) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view instanceof az8) {
                cn.h3(new k(((az8) view).getTextView(), (byte) 5), 300L);
                this.k0 = -1;
            }
            this.j0 = false;
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        D0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Y = true;
        if (this.g0) {
            j38.e().n(this, j38.r4);
            p94 p94Var = this.V;
            if (p94Var != null) {
                this.e.removeView(p94Var);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            t0(false);
            izb izbVar = this.U;
            if (izbVar != null) {
                izbVar.f();
            }
            az8 az8Var = this.f0;
            if (az8Var != null) {
                az8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                cn.x1(this.f0.getEditField());
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vy8 vy8Var = this.b;
        if (vy8Var != null) {
            vy8Var.f();
        }
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        g10 g10Var;
        float f;
        super.onThemeColorsChanged();
        try {
            b9c b9cVar = this.c;
            if (b9cVar != null) {
                for (int i2 = 0; i2 < b9cVar.getChildCount(); i2++) {
                    View childAt = b9cVar.getChildAt(i2);
                    vp9 W = b9cVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof az8) && (g10Var = ((az8) childAt).d) != null)) {
                        int themedColor = getThemedColor(l8c.A6);
                        if (g10Var.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.6f;
                        }
                        g10Var.setTextColor(l8c.q1(f, themedColor));
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void p0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new rp1(this, f, (byte) 7));
        ofFloat.addListener(new qy8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean q0(boolean z) {
        int i;
        int i2;
        boolean z2;
        TLRPC.MessageMedia messageMedia = this.D0;
        boolean z3 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z4 = false;
        if (z3) {
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i3 = 0;
            for (int i4 = 0; i4 < Math.min(this.H, charSequenceArr.length); i4++) {
                if (!TextUtils.isEmpty(charSequenceArr[i4])) {
                    i3++;
                }
            }
            if ((!this.M && !TextUtils.equals(todoList.title.text, va2.m0(this.I))) || i3 != todoList.list.size()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                for (int i5 = 0; i5 < i3; i5++) {
                    if (!TextUtils.equals(charSequenceArr[i5].toString(), todoList.list.get(i5).title.text)) {
                        break;
                    }
                }
            }
            z4 = z2;
        } else {
            boolean isEmpty = TextUtils.isEmpty(va2.m0(this.I));
            if (isEmpty) {
                for (int i6 = 0; i6 < this.H && (isEmpty = TextUtils.isEmpty(va2.m0(charSequenceArr[i6]))); i6++) {
                }
            }
            z4 = isEmpty;
        }
        if (z && !z4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            if (z5) {
                i = 2131752510;
            } else {
                i = 2131752516;
            }
            String M0 = xo6.M0(i, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (z5) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            efVar.X = xo6.M0(i2, null);
            alertDialog$Builder.j(xo6.M0(2131747142, null), new xc8(this, (byte) 14));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            showDialog(efVar);
        }
        return z4;
    }

    public final void r0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy8.r0():void");
    }

    public final void s0() {
        if (this.F0) {
            this.V.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
            layoutParams.height -= cn.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            p0(-cn.M(120.0f));
        }
    }

    public final void t0(boolean z) {
        if (this.g0) {
            if (this.T) {
                p94 p94Var = this.V;
                p94Var.T.I0();
                p94Var.M.scrollTo(0, 0);
                p94Var.D(1);
                p94Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.z();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                p94 p94Var2 = this.V;
                if (p94Var2 != null && p94Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                    ofFloat.addUpdateListener(new oy8(this, (byte) 1));
                    ofFloat.addListener(new qy8(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                u0();
            }
        }
    }

    public final void u0() {
        p94 p94Var;
        o22 emojiButton;
        if (!this.T && (p94Var = this.V) != null && p94Var.getVisibility() != 8) {
            az8 az8Var = this.f0;
            if (az8Var != null && (emojiButton = az8Var.getEmojiButton()) != null) {
                emojiButton.j(m22.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void w0(az8 az8Var, boolean z) {
        vp9 W;
        if (this.g0 && z) {
            if (this.f0 == az8Var && this.T && this.F0) {
                s0();
                this.T = false;
            }
            az8 az8Var2 = this.f0;
            this.f0 = az8Var;
            az8Var.setEmojiButtonVisibility(true);
            o22 emojiButton = az8Var.getEmojiButton();
            m22 m22Var = m22.e;
            emojiButton.j(m22Var, false);
            b9c b9cVar = this.c;
            View I = b9cVar.I(az8Var);
            if (I == null) {
                W = null;
            } else {
                W = b9cVar.W(I);
            }
            izb izbVar = this.U;
            if (izbVar != null) {
                izbVar.f();
                izb izbVar2 = this.U;
                if (izbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof az8) && izbVar2.getDelegate() != view) {
                        this.U.setDelegate((az8) view);
                    }
                }
            }
            if (az8Var2 != null && az8Var2 != az8Var) {
                if (this.T) {
                    s0();
                    t0(false);
                    y0();
                }
                az8Var2.setEmojiButtonVisibility(false);
                az8Var2.getEmojiButton().j(m22Var, false);
            }
        }
    }

    public final void x0(az8 az8Var) {
        this.f0 = az8Var;
        if (this.T) {
            s0();
            y0();
            return;
        }
        C0(1);
    }

    public final void y0() {
        int i;
        this.W.e = true;
        EditTextBoldCursor editField = this.f0.getEditField();
        editField.requestFocus();
        cn.I3(editField);
        if (cn.D) {
            i = 0;
        } else {
            i = 2;
        }
        C0(i);
        if (!cn.D && !this.c0 && !cn.E && !cn.S1()) {
            this.X = true;
            kk7 kk7Var = this.C0;
            cn.r(kk7Var);
            cn.h3(kk7Var, 100L);
        }
    }

    public final void z0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
