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
public final class zf8 extends e implements ut7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final ss6 K;
    public ce9 L;
    public v30 M;
    public vf8 N;
    public pab O;
    public mn2 P;
    public t7 Q;
    public c8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final gw1 V;
    public if9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public p66 b0;
    public final ArrayList c;
    public vb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public tw3 e0;
    public final ArrayList f;
    public ImageView f0;
    public uf8 g0;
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
    public xf8 t0;
    public yf8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final tf8 y0;

    public zf8(int i, ss6 ss6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, gw1 gw1Var, boolean z2) {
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
        this.y0 = new tf8(this);
        this.K = ss6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = gw1Var;
        this.F = z;
        this.s0 = z2;
        if (ss6Var == null) {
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
            this.v0 = svb.jh;
            this.w0 = svb.Wg;
            this.x0 = svb.Xg;
            return;
        }
        this.v0 = svb.h5;
        this.w0 = svb.j5;
        this.x0 = svb.I5;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.da));
    }

    public final int b0(int i, Object obj) {
        Object obj2;
        boolean z = obj instanceof ct6;
        if (z) {
            obj2 = Integer.valueOf(((ct6) obj).C);
        } else if (obj instanceof gt6) {
            obj2 = ((gt6) obj).B;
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
                m0();
            }
            if (i >= 0) {
                if (z) {
                    ((ct6) obj).e();
                } else if (obj instanceof gt6) {
                    ((gt6) obj).e();
                }
                this.y0.X(i);
            }
            return indexOf;
        }
        hashMap.put(obj2, obj);
        arrayList.add(obj2);
        return -1;
    }

    public final void c0() {
        this.n.clear();
        v30 v30Var = this.M;
        if (v30Var != null) {
            v30Var.f();
        }
        this.O.e(false, true);
        h0();
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        qwb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        qwb.l(aVar2, 5, i2, null);
        qwb.l(this.actionBar, 1, i2, null);
        qwb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        ss6 ss6Var = this.K;
        if (ss6Var != null) {
            this.actionBar.setTitle(ss6Var.c);
        } else if (!z2) {
            this.actionBar.setTitle(fg6.M0(2131745434, null));
        } else if (z2) {
            this.actionBar.setTitle(fg6.M0(2131745437, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 20));
        if (this.m0) {
            t7 a = this.actionBar.x().a(0, 2131231250);
            a.setSubMenuDelegate(new xu4(this, (byte) 21));
            this.R = a.e(1, 2131232216, fg6.M0(2131745018, null));
            a.e(2, 2131232273, fg6.M0(2131747471, null));
        }
        if (ss6Var == null) {
            t7 a2 = this.actionBar.x().a(0, 2131232510);
            a2.N();
            a2.I = new fn0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            qwb.X(searchField, i2, null);
            qwb.v(searchField, i2, null);
            qwb.D(searchField, svb.Me, null);
            if (!z2) {
                this.Q.setSearchFieldHint(fg6.M0(2131745434, null));
            } else if (z2) {
                this.Q.setSearchFieldHint(fg6.M0(2131745437, null));
            }
        }
        uf8 uf8Var = new uf8(this, context);
        this.g0 = uf8Var;
        qwb.h(i, null, uf8Var);
        this.fragmentView = this.g0;
        ce9 ce9Var = new ce9(context, null);
        this.L = ce9Var;
        ce9Var.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        ce9 ce9Var2 = this.L;
        ?? ba5Var = new ba5(4);
        this.N = ba5Var;
        ce9Var2.setLayoutManager(ba5Var);
        this.N.O = new gs1(this, (byte) 12);
        this.g0.addView(this.L, n0f.e(-1, -1, 51));
        ce9 ce9Var3 = this.L;
        v30 v30Var = new v30(this, context, (byte) 12);
        this.M = v30Var;
        ce9Var3.setAdapter(v30Var);
        qwb.H(this.L, i, null);
        this.L.setOnItemClickListener(new hk4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new sf8(this, (byte) 3));
        }
        if9 if9Var = new if9(new pm4(this));
        this.W = if9Var;
        if (this.I != 1) {
            this.L.F.add(if9Var);
        }
        mn2 mn2Var = new mn2(context, getResourceProvider(), (byte) 3);
        this.P = mn2Var;
        mn2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        pab pabVar = new pab(context, this.P, 1, getResourceProvider());
        this.O = pabVar;
        pabVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        qwb.X(this.O.d, svb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        pab pabVar2 = this.O;
        if (ss6Var != null) {
            pabVar2.d.setText(fg6.M0(2131747859, null));
        } else {
            pabVar2.d.setText(fg6.M0(2131747848, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, n0f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new wr7(this, (byte) 2));
        if (ss6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(2131231244);
            this.d0.setTranslationY(ul.M(48.0f));
            this.g0.addView(this.d0, n0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            qwb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(ul.M(48.0f));
            this.g0.addView(this.a0, n0f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new i12((byte) 20));
            tw3 tw3Var = this.e0;
            if (tw3Var != null) {
                tw3Var.q();
            }
            this.e0 = new tw3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(qh7.s1(uic.t0).H0())});
            this.e0.setHint(fg6.M0(2131754447, null));
            this.e0.v();
            fw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new fm6(this, (byte) 6));
            p66 p66Var = new p66((byte) 9, context, this);
            this.b0 = p66Var;
            p66Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, n0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(svb.h0(ul.M(56.0f), svb.x0(null, svb.S5, false), svb.x0(null, svb.T5, false)));
            this.f0.setImageResource(2131230879);
            this.f0.setImportantForAccessibility(2);
            qwb.s(this.f0, svb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new mj((byte) 9));
            this.b0.addView(this.f0, n0f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new os7(this, (byte) 14));
            this.f0.setOnLongClickListener(new rt(this, (byte) 9));
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(ul.M(12.0f));
            textPaint.setTypeface(ul.o());
            vb vbVar = new vb((byte) 26, context, this);
            this.c0 = vbVar;
            vbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, n0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        if ((ss6Var != null || !z2 || z2) && this.J) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.L.setEmptyView(this.O);
        ce9 ce9Var4 = this.L;
        ce9Var4.X1 = true;
        ce9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final se8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof se8) {
                se8 se8Var = (se8) childAt;
                int intValue = ((Integer) se8Var.getTag()).intValue();
                ss6 ss6Var = this.K;
                if (ss6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= ss6Var.e.size())) {
                    if (intValue == i) {
                        return se8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        qh7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        qh7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        gk7.a0(this.currentAccount).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        i0(str, "", z, false);
    }

    public final void f0(View view, Object obj) {
        boolean z;
        int i = 1;
        if (b0(-1, obj) == -1) {
            z = true;
        } else {
            z = false;
        }
        if (view instanceof hma) {
            ((hma) view).b(this.c.contains(Integer.valueOf(((ct6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        if (!z) {
            i = 2;
        }
        n0(i);
        this.t0.g();
    }

    public final void g0(EditTextBoldCursor editTextBoldCursor) {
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
        i0(obj, "", z, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(fg6.M0(2131747848, null));
        } else {
            this.O.d.setText(fg6.a0("NoResultFoundFor", null, 2131747845, this.w));
        }
        o0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.v0));
        arrayList.add(new swb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.v0));
        arrayList.add(new swb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        arrayList.add(new swb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        arrayList.add(new swb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.x0));
        arrayList.add(new swb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        t7 t7Var = this.Q;
        if (t7Var != null) {
            editTextBoldCursor = t7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new swb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.w0));
        arrayList.add(new swb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, this.v0));
        arrayList.add(new swb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(to9.k(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    public final void i0(String str, String str2, boolean z, boolean z2) {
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
        qh7 s1 = qh7.s1(this.currentAccount);
        qh7 s12 = qh7.s1(this.currentAccount);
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
                qh7 s13 = qh7.s1(this.currentAccount);
                if (z) {
                    str5 = s13.r3;
                } else {
                    str5 = s13.s3;
                }
                tL_contacts_resolveUsername.username = str5;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new w91((byte) 10, this, z));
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
        tL_messages_getInlineBotResults.bot = qh7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        gw1 gw1Var = this.V;
        if (gw1Var != null) {
            long a = gw1Var.a();
            if (ai3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new if7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ul.B(svb.x0(null, svb.a7, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (!hashMap.isEmpty() && this.t0 != null && !this.T) {
            tw3 tw3Var = this.e0;
            if (tw3Var != null && tw3Var.a.length() > 0) {
                Object obj = hashMap.get(this.c.get(0));
                if (obj instanceof ct6) {
                    ((ct6) obj).a = this.e0.getText().toString();
                } else if (obj instanceof gt6) {
                    ((gt6) obj).I = this.e0.getText().toString();
                }
            }
            this.T = true;
            this.t0.q(i, false, z);
            if (this.U != 2) {
                xf8 xf8Var = this.t0;
                if (xf8Var == null || xf8Var.e()) {
                    finishFragment();
                }
            }
        }
    }

    public final void k0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i > 0 && this.a) {
            this.I = 1;
        }
    }

    public final boolean l0(boolean z, boolean z2) {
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
                    ul.v1(this.e0.getEditText());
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
                    p66 p66Var = this.b0;
                    Property property = View.SCALE_X;
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(p66Var, property, f5));
                    p66 p66Var2 = this.b0;
                    Property property2 = View.SCALE_Y;
                    if (z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(p66Var2, property2, f6));
                    p66 p66Var3 = this.b0;
                    Property property3 = View.ALPHA;
                    if (z) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(p66Var3, property3, f7));
                    vb vbVar = this.c0;
                    if (z) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.2f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(vbVar, property, f8));
                    vb vbVar2 = this.c0;
                    if (z) {
                        f10 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(vbVar2, property2, f10));
                    vb vbVar3 = this.c0;
                    if (!z) {
                        f11 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(vbVar3, property3, f11));
                    FrameLayout frameLayout2 = this.a0;
                    Property property4 = View.TRANSLATION_Y;
                    if (z) {
                        M2 = 0.0f;
                    } else {
                        M2 = ul.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(frameLayout2, property4, M2));
                    View view = this.d0;
                    if (!z) {
                        f9 = ul.M(48.0f);
                    }
                    arrayList.add(ObjectAnimator.ofFloat(view, property4, f9));
                    this.l0.playTogether(arrayList);
                    this.l0.setInterpolator(new DecelerateInterpolator());
                    this.l0.setDuration(180L);
                    this.l0.addListener(new oi4((byte) 21, this, z));
                    this.l0.start();
                    return true;
                }
                p66 p66Var4 = this.b0;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                p66Var4.setScaleX(f);
                p66 p66Var5 = this.b0;
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.2f;
                }
                p66Var5.setScaleY(f2);
                p66 p66Var6 = this.b0;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                p66Var6.setAlpha(f3);
                vb vbVar4 = this.c0;
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.2f;
                }
                vbVar4.setScaleX(f4);
                vb vbVar5 = this.c0;
                if (z) {
                    f10 = 1.0f;
                }
                vbVar5.setScaleY(f10);
                vb vbVar6 = this.c0;
                if (!z) {
                    f11 = 0.0f;
                }
                vbVar6.setAlpha(f11);
                FrameLayout frameLayout3 = this.a0;
                if (z) {
                    M = 0.0f;
                } else {
                    M = ul.M(48.0f);
                }
                frameLayout3.setTranslationY(M);
                View view2 = this.d0;
                if (!z) {
                    f9 = ul.M(48.0f);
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

    public final void m0() {
        boolean z;
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z2 = childAt instanceof se8;
                ss6 ss6Var = this.K;
                ArrayList arrayList = this.c;
                if (z2) {
                    se8 se8Var = (se8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    int i2 = -1;
                    if (ss6Var != null) {
                        ct6 ct6Var = (ct6) ss6Var.e.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(Integer.valueOf(ct6Var.C));
                        }
                        se8Var.setNum(i2);
                    } else {
                        gt6 gt6Var = (gt6) this.f.get(num.intValue());
                        if (this.e) {
                            i2 = arrayList.indexOf(gt6Var.B);
                        }
                        se8Var.setNum(i2);
                    }
                } else if (childAt instanceof hma) {
                    hma hmaVar = (hma) childAt;
                    if (arrayList.indexOf(Integer.valueOf(((ct6) ss6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hmaVar.b(z, false);
                }
            }
        }
    }

    public final void n0(int i) {
        boolean z;
        float f;
        int size = this.b.size();
        vb vbVar = this.c0;
        boolean z2 = true;
        if (size == 0) {
            vbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            if (i == 0) {
                z2 = false;
            }
            l0(false, z2);
            return;
        }
        vbVar.invalidate();
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!l0(true, z) && i != 0) {
            this.c0.setPivotX(ul.M(21.0f));
            this.c0.setPivotY(ul.M(12.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            vb vbVar2 = this.c0;
            Property property = View.SCALE_X;
            float f2 = 0.9f;
            if (i == 1) {
                f = 1.1f;
            } else {
                f = 0.9f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vbVar2, property, f, 1.0f);
            vb vbVar3 = this.c0;
            Property property2 = View.SCALE_Y;
            if (i == 1) {
                f2 = 1.1f;
            }
            animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(vbVar3, property2, f2, 1.0f));
            animatorSet.setInterpolator(new OvershootInterpolator());
            animatorSet.setDuration(180L);
            animatorSet.start();
            return;
        }
        this.c0.setPivotX(0.0f);
        this.c0.setPivotY(0.0f);
    }

    public final void o0() {
        String str;
        v30 v30Var = this.M;
        if (v30Var != null) {
            v30Var.f();
        }
        if (!this.r && (this.n.size() <= 0 || ((str = this.w) != null && !TextUtils.isEmpty(str)))) {
            this.O.e(false, true);
        } else {
            this.O.e(true, true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tw3 tw3Var = this.e0;
        if (tw3Var != null && tw3Var.e) {
            if (z) {
                tw3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.s);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        yt7.f(this.currentAccount).n(this, yt7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        tw3 tw3Var = this.e0;
        if (tw3Var != null) {
            tw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPanTranslationUpdate(float f) {
        ce9 ce9Var = this.L;
        if (ce9Var == null) {
            return;
        }
        if (this.e0.e) {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
            return;
        }
        ce9Var.setTranslationY(f);
    }

    @Override
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.M;
        if (v30Var != null) {
            v30Var.f();
        }
        tw3 tw3Var = this.e0;
        if (tw3Var != null) {
            tw3Var.v();
        }
        t7 t7Var = this.Q;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                g0(this.Q.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (z && (t7Var = this.Q) != null) {
            ul.G3(t7Var.getSearchField());
        }
    }
}
