package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zh8 extends e implements nv7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final iu6 K;
    public dg9 L;
    public t82 M;
    public vh8 N;
    public wcb O;
    public do2 P;
    public t7 Q;
    public c8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final gw1 V;
    public ih9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public s86 b0;
    public final ArrayList c;
    public wb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public lx3 e0;
    public final ArrayList f;
    public ImageView f0;
    public uh8 g0;
    public final HashMap h;
    public byte h0;
    public final TextPaint i0;
    public final RectF j0;
    public final Paint k0;
    public AnimatorSet l0;
    public boolean m0;
    public final ArrayList n;
    public o8 n0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout o0;
    public c8[] p0;
    public String q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public final boolean s0;
    public xh8 t0;
    public yh8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final th8 y0;

    public zh8(int i, iu6 iu6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, gw1 gw1Var, boolean z2) {
        super(null);
        this.f = new ArrayList();
        this.h = new HashMap();
        this.n = new ArrayList();
        this.s = true;
        this.J = true;
        this.S = 100;
        this.h0 = (byte) 3;
        this.i0 = new TextPaint(1);
        this.j0 = new RectF();
        this.k0 = new Paint(1);
        this.r0 = true;
        this.y0 = new th8(this);
        this.K = iu6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = gw1Var;
        this.F = z;
        this.s0 = z2;
        if (iu6Var == null) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("web_recent_search", 0);
            int i3 = sharedPreferences.getInt("count", 0);
            for (int i4 = 0; i4 < i3; i4++) {
                String string = sharedPreferences.getString("recent" + i4, null);
                if (string == null) {
                    break;
                }
                this.n.add(string);
            }
        }
        if (z2) {
            this.v0 = cyb.dh;
            this.w0 = cyb.Qg;
            this.x0 = cyb.Rg;
            return;
        }
        this.v0 = cyb.b5;
        this.w0 = cyb.d5;
        this.x0 = cyb.C5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.X9));
    }

    public final int c0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof tu6;
        if (z) {
            obj2 = Integer.valueOf(((tu6) obj).C);
        } else if (obj instanceof xu6) {
            obj2 = ((xu6) obj).B;
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return -1;
        }
        HashMap hashMap = this.b;
        boolean containsKey = hashMap.containsKey(obj2);
        ArrayList arrayList = this.c;
        if (containsKey) {
            hashMap.remove(obj2);
            int indexOf = arrayList.indexOf(obj2);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            if (this.e) {
                n0();
            }
            if (i >= 0) {
                if (z) {
                    ((tu6) obj).e();
                } else if (obj instanceof xu6) {
                    ((xu6) obj).e();
                }
                this.y0.X(i);
            }
            return indexOf;
        }
        hashMap.put(obj2, obj);
        arrayList.add(obj2);
        return -1;
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        ezb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        ezb.l(aVar2, 5, i2, null);
        ezb.l(this.actionBar, 1, i2, null);
        ezb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        iu6 iu6Var = this.K;
        if (iu6Var != null) {
            this.actionBar.setTitle(iu6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(hi6.M0(2131745401, null));
        } else if (z2) {
            this.actionBar.setTitle(hi6.M0(2131745404, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 20));
        if (this.m0) {
            t7 a = this.actionBar.x().a(0, 2131231250);
            a.setSubMenuDelegate(new xl4(this, (byte) 25));
            this.R = a.e(1, 2131232218, hi6.M0(2131744979, null));
            a.e(2, 2131232275, hi6.M0(2131747438, null));
        }
        if (iu6Var == null) {
            t7 a2 = this.actionBar.x().a(0, 2131232512);
            a2.N();
            a2.I = new ln0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            ezb.X(searchField, i2, null);
            ezb.v(searchField, i2, null);
            ezb.D(searchField, cyb.Ge, null);
            if (!z2) {
                this.Q.setSearchFieldHint(hi6.M0(2131745401, null));
            } else if (z2) {
                this.Q.setSearchFieldHint(hi6.M0(2131745404, null));
            }
        }
        uh8 uh8Var = new uh8(this, context);
        this.g0 = uh8Var;
        ezb.h(i, null, uh8Var);
        this.fragmentView = this.g0;
        dg9 dg9Var = new dg9(context, null);
        this.L = dg9Var;
        dg9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        dg9 dg9Var2 = this.L;
        ?? ac5Var = new ac5(4);
        this.N = ac5Var;
        dg9Var2.setLayoutManager(ac5Var);
        this.N.O = new is1(this, (byte) 12);
        this.g0.addView(this.L, h3f.e(-1, -1, 51));
        dg9 dg9Var3 = this.L;
        t82 t82Var = new t82(this, context, (byte) 11);
        this.M = t82Var;
        dg9Var3.setAdapter(t82Var);
        ezb.H(this.L, i, null);
        this.L.setOnItemClickListener(new zk4(this, (byte) 19));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new sh8(this, (byte) 3));
        }
        ih9 ih9Var = new ih9(new v64(this));
        this.W = ih9Var;
        if (this.I != 1) {
            this.L.F.add(ih9Var);
        }
        do2 do2Var = new do2(context, getResourceProvider(), (byte) 3);
        this.P = do2Var;
        do2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        wcb wcbVar = new wcb(context, this.P, 1, getResourceProvider());
        this.O = wcbVar;
        wcbVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        ezb.X(this.O.d, cyb.s6, getResourceProvider());
        this.O.addView(this.P, 0);
        wcb wcbVar2 = this.O;
        if (iu6Var != null) {
            wcbVar2.d.setText(hi6.M0(2131747826, null));
        } else {
            wcbVar2.d.setText(hi6.M0(2131747815, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, h3f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new zo7(this, (byte) 3));
        if (iu6Var == null) {
            p0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(2131231244);
            this.d0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.d0, h3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            ezb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.a0, h3f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new y52((byte) 16));
            lx3 lx3Var = this.e0;
            if (lx3Var != null) {
                lx3Var.q();
            }
            this.e0 = new lx3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(lj7.s1(dlc.t0).H0())});
            this.e0.setHint(hi6.M0(2131754447, null));
            this.e0.v();
            xw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new pm6(this, (byte) 8));
            s86 s86Var = new s86((byte) 9, context, this);
            this.b0 = s86Var;
            s86Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, h3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(cyb.f0(bm.M(56.0f), cyb.v0(null, cyb.M5, false), cyb.v0(null, cyb.N5, false)));
            this.f0.setImageResource(2131230879);
            this.f0.setImportantForAccessibility(2);
            ezb.s(this.f0, cyb.O5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new sj((byte) 9));
            this.b0.addView(this.f0, h3f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new dc7(this, (byte) 17));
            this.f0.setOnLongClickListener(new yt(this, (byte) 9));
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(bm.M(12.0f));
            textPaint.setTypeface(bm.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.c0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, h3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        if ((iu6Var != null || !z2 || z2) && this.J) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.L.setEmptyView(this.O);
        dg9 dg9Var4 = this.L;
        dg9Var4.X1 = true;
        dg9Var4.Y1 = false;
        o0(0);
        return this.fragmentView;
    }

    public final void d0() {
        this.n.clear();
        t82 t82Var = this.M;
        if (t82Var != null) {
            t82Var.f();
        }
        this.O.e(false, true);
        i0();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.s) {
            removeSelfFromStack(true);
        }
    }

    public final tg8 e0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof tg8) {
                tg8 tg8Var = (tg8) childAt;
                int intValue = ((Integer) tg8Var.getTag()).intValue();
                iu6 iu6Var = this.K;
                if (iu6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= iu6Var.e.size())) {
                    if (intValue == i) {
                        return tg8Var;
                    }
                }
            }
        }
        return null;
    }

    public final void f0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        lj7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        lj7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        zl7.a0(this.currentAccount).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        j0(str, "", z, false);
    }

    public final void g0(View view, Object obj) {
        boolean z;
        int i = 1;
        if (c0(-1, obj) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (view instanceof ioa) {
            ((ioa) view).b(this.c.contains(Integer.valueOf(((tu6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        o0(i);
        this.t0.h();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.v0));
        arrayList.add(new gzb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.v0));
        arrayList.add(new gzb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        arrayList.add(new gzb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        arrayList.add(new gzb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.x0));
        arrayList.add(new gzb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        t7 t7Var = this.Q;
        if (t7Var != null) {
            editTextBoldCursor = t7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new gzb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.w0));
        arrayList.add(new gzb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, this.v0));
        arrayList.add(new gzb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.R9));
        return arrayList;
    }

    public final void h0(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        if (this.a) {
            z = true;
        } else {
            z = false;
        }
        j0(obj, "", z, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(hi6.M0(2131747815, null));
        } else {
            this.O.d.setText(hi6.a0("NoResultFoundFor", null, 2131747812, this.w));
        }
        p0();
    }

    public final void i0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(ps9.j(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (bm.B(cyb.v0(null, cyb.U6, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0(String str, String str2, boolean z, boolean z2) {
        String str3;
        String str4;
        String str5;
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.H = str;
        this.r = true;
        lj7 s1 = lj7.s1(this.currentAccount);
        lj7 s12 = lj7.s1(this.currentAccount);
        if (z) {
            str3 = s12.r3;
        } else {
            str3 = s12.s3;
        }
        TLObject c2 = s1.c2(str3);
        if (!(c2 instanceof TLRPC.User)) {
            if (z2 && !this.G) {
                this.G = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                lj7 s13 = lj7.s1(this.currentAccount);
                if (z) {
                    str5 = s13.r3;
                } else {
                    str5 = s13.s3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new fa1((byte) 10, this, z));
                return;
            }
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        tL_messages_getInlineBotResults.query = str4;
        tL_messages_getInlineBotResults.bot = lj7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        gw1 gw1Var = this.V;
        if (gw1Var != null) {
            long a = gw1Var.a();
            if (si3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new ah7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void k0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.t0 != null && !this.T) {
            lx3 lx3Var = this.e0;
            if (lx3Var != null && lx3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof tu6) {
                    ((tu6) obj).a = this.e0.getText().toString();
                } else if (obj instanceof xu6) {
                    ((xu6) obj).I = this.e0.getText().toString();
                }
            }
            this.T = true;
            this.t0.l(i, false, z);
            if (this.U != 2) {
                xh8 xh8Var = this.t0;
                if (xh8Var == null || xh8Var.e()) {
                    finishFragment();
                }
            }
        }
    }

    public final void l0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i > 0 && this.a) {
            this.I = 1;
        }
    }

    public final boolean m0(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        float M;
        float f5;
        float f6;
        float f7;
        float f8;
        float M2;
        if (this.e0 != null) {
            if (this.a0.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z != z3) {
                AnimatorSet animatorSet = this.l0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                FrameLayout frameLayout = this.a0;
                if (z) {
                    num = 1;
                } else {
                    num = null;
                }
                frameLayout.setTag(num);
                if (this.e0.getEditText().isFocused()) {
                    bm.w1(this.e0.getEditText());
                }
                this.e0.m(true);
                if (z) {
                    this.a0.setVisibility(0);
                    this.b0.setVisibility(0);
                }
                float f9 = 0.0f;
                float f10 = 0.2f;
                float f11 = 1.0f;
                if (z2) {
                    this.l0 = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    s86 s86Var = this.b0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(s86Var, property, f5));
                    s86 s86Var2 = this.b0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(s86Var2, property2, f6));
                    s86 s86Var3 = this.b0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(s86Var3, property3, f7));
                    wb wbVar = this.c0;
                    if (z) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar, property, f8));
                    wb wbVar2 = this.c0;
                    if (z) {
                        f10 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar2, property2, f10));
                    wb wbVar3 = this.c0;
                    if (!z) {
                        f11 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(wbVar3, property3, f11));
                    FrameLayout frameLayout2 = this.a0;
                    Property property4 = View.TRANSLATION_Y;
                    if (z) {
                        M2 = 0.0f;
                    } else {
                        M2 = bm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.d0;
                    if (!z) {
                        f9 = bm.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.l0.playTogether(arrayList);
                    this.l0.setInterpolator(new DecelerateInterpolator());
                    this.l0.setDuration(180L);
                    this.l0.addListener(new fj4((byte) 21, this, z));
                    this.l0.start();
                    return true;
                }
                s86 s86Var4 = this.b0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                s86Var4.setScaleX(f);
                s86 s86Var5 = this.b0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                s86Var5.setScaleY(f2);
                s86 s86Var6 = this.b0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                s86Var6.setAlpha(f3);
                wb wbVar4 = this.c0;
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.2f;
                }
                wbVar4.setScaleX(f4);
                wb wbVar5 = this.c0;
                if (z) {
                    f10 = 1.0f;
                }
                wbVar5.setScaleY(f10);
                wb wbVar6 = this.c0;
                if (!z) {
                    f11 = 0.0f;
                }
                wbVar6.setAlpha(f11);
                FrameLayout frameLayout3 = this.a0;
                if (z) {
                    M = 0.0f;
                } else {
                    M = bm.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.d0;
                if (!z) {
                    f9 = bm.M(48.0f);
                }
                view2.setTranslationY(f9);
                if (!z) {
                    this.a0.setVisibility(4);
                    this.b0.setVisibility(4);
                }
                return true;
            }
        }
        return false;
    }

    public final void n0() {
        boolean z;
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z2 = childAt instanceof tg8;
                iu6 iu6Var = this.K;
                ArrayList arrayList = this.c;
                if (z2) {
                    tg8 tg8Var = (tg8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (iu6Var != null) {
                        tu6 tu6Var = (tu6) iu6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(tu6Var.C));
                        }
                        tg8Var.setNum(i2);
                    } else {
                        xu6 xu6Var = (xu6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(xu6Var.B);
                        }
                        tg8Var.setNum(i2);
                    }
                } else if (childAt instanceof ioa) {
                    ioa ioaVar = (ioa) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((tu6) iu6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ioaVar.b(z, false);
                }
            }
        }
    }

    public final void o0(int i) {
        boolean z;
        float f;
        int size = this.b.size();
        wb wbVar = this.c0;
        boolean z2 = true;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            if (i == 0) {
                z2 = false;
            }
            m0(false, z2);
            return;
        }
        wbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!m0(true, z) && i != 0) {
            this.c0.setPivotX(bm.M(21.0f));
            this.c0.setPivotY(bm.M(12.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            wb wbVar2 = this.c0;
            Property property = View.SCALE_X;
            float f2 = 0.9f;
            if (i == 1) {
                f = 1.1f;
            } else {
                f = 0.9f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wbVar2, property, f, 1.0f);
            wb wbVar3 = this.c0;
            Property property2 = View.SCALE_Y;
            if (i == 1) {
                f2 = 1.1f;
            }
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(wbVar3, property2, f2, 1.0f));
            animatorSet.setInterpolator(new OvershootInterpolator());
            animatorSet.setDuration(180L);
            animatorSet.start();
            return;
        }
        this.c0.setPivotX(0.0f);
        this.c0.setPivotY(0.0f);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        lx3 lx3Var = this.e0;
        if (lx3Var != null && lx3Var.e) {
            if (z) {
                lx3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        rv7.f(this.currentAccount).n(this, rv7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        lx3 lx3Var = this.e0;
        if (lx3Var != null) {
            lx3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        dg9 dg9Var = this.L;
        if (dg9Var == null) {
            return;
        }
        if (this.e0.e) {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
            return;
        }
        dg9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.M;
        if (t82Var != null) {
            t82Var.f();
        }
        lx3 lx3Var = this.e0;
        if (lx3Var != null) {
            lx3Var.v();
        }
        t7 t7Var = this.Q;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                h0(this.Q.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (z && (t7Var = this.Q) != null) {
            bm.H3(t7Var.getSearchField());
        }
    }

    public final void p0() {
        String str;
        t82 t82Var = this.M;
        if (t82Var != null) {
            t82Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.O.e(false, true);
        } else {
            this.O.e(true, true);
        }
    }
}
