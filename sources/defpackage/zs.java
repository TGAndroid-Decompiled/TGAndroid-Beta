package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zs extends e implements ut7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final qm6 a;
    public ys b;
    public j54 c;
    public l96 d;
    public ce9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public qg2 w;
    public int x;
    public int y;

    public zs(int i) {
        super(null);
        this.a = new qm6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.Hi));
        hashSet.add(Integer.valueOf(svb.Gi));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void b0() {
        long j;
        boolean z;
        if (!this.J && !this.r) {
            this.J = true;
            j54 j54Var = this.c;
            if (j54Var != null && !this.n) {
                j54Var.b();
            }
            ys ysVar = this.b;
            if (ysVar != null) {
                ysVar.f();
            }
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) f10.g(1, arrayList)).set.id;
            }
            tL_messages_getArchivedStickers.offset_id = j;
            tL_messages_getArchivedStickers.limit = 15;
            boolean z2 = false;
            byte b = this.I;
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_messages_getArchivedStickers.masks = z;
            if (b == 5) {
                z2 = true;
            }
            tL_messages_getArchivedStickers.emojis = z2;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new nf(this, (byte) 1)), this.classGuid);
        }
    }

    public final void c0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
        boolean z;
        if (!this.s) {
            ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_archivedStickers.sets;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(i2);
                i2++;
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                Long valueOf = Long.valueOf(stickerSetCovered2.set.id);
                HashSet hashSet = this.f;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(stickerSetCovered2.set.id));
                    this.h.add(stickerSetCovered2);
                    i++;
                }
            }
            if (i <= 0) {
                z = true;
            } else {
                z = false;
            }
            this.r = z;
            this.J = false;
            this.n = true;
            j54 j54Var = this.c;
            if (j54Var != null) {
                j54Var.c();
            }
            d0();
            ys ysVar = this.b;
            if (ysVar != null) {
                ysVar.f();
                return;
            }
            return;
        }
        this.w = new qg2(this, tL_messages_archivedStickers, (byte) 24);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        ata ataVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            ataVar.setTitle(fg6.M0(2131754113, null));
        } else if (b == 5) {
            ataVar.setTitle(fg6.M0(2131754119, null));
        } else {
            ataVar.setTitle(fg6.M0(2131754118, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 2));
        this.b = new ys(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.c = j54Var;
        if (b == 0) {
            j54Var.setText(fg6.M0(2131754110, null));
        } else {
            j54Var.setText(fg6.M0(2131754115, null));
        }
        boolean z = this.J;
        j54 j54Var2 = this.c;
        if (z) {
            j54Var2.b();
        } else {
            j54Var2.c();
        }
        ce9 ce9Var = new ce9(context, null);
        this.e = ce9Var;
        ce9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        ce9 ce9Var2 = this.e;
        l96 l96Var = new l96(1, false);
        this.d = l96Var;
        ce9Var2.setLayoutManager(l96Var);
        this.e.y1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, n0f.c(-1.0f, -1));
        frameLayout.addView(this.c, n0f.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 4));
        this.e.setOnScrollListener(new y(this, (byte) 2));
        return this.fragmentView;
    }

    public final void d0() {
        int i;
        this.H = 0;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            byte b = this.I;
            if (b != 0 && b != 5) {
                i = -1;
            } else {
                i = this.H;
                this.H = i + 1;
            }
            this.x = i;
            int i2 = this.H;
            this.y = i2;
            this.E = arrayList.size() + i2;
            int size = arrayList.size() + this.H;
            this.H = size;
            if (!this.r) {
                this.H = size + 1;
                this.F = size;
                this.G = -1;
                return;
            }
            this.H = size + 1;
            this.G = size;
            this.F = -1;
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ce9 ce9Var;
        ws wsVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == yt7.a1) {
            ArrayList arrayList2 = new ArrayList((List) objArr[0]);
            int size = arrayList2.size() - 1;
            while (true) {
                arrayList = this.h;
                if (size < 0) {
                    break;
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    } else if (((TLRPC.StickerSetCovered) arrayList.get(i3)).set.id == ((TLRPC.StickerSetCovered) arrayList2.get(size)).set.id) {
                        arrayList2.remove(size);
                        break;
                    } else {
                        i3++;
                    }
                }
                size--;
            }
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(0, arrayList2);
                d0();
                ys ysVar = this.b;
                if (ysVar != null) {
                    ysVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == yt7.z0 && (ce9Var = this.e) != null) {
            int childCount = ce9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof ws) && (stickersSet = (wsVar = (ws) childAt).getStickersSet()) != null) {
                    boolean D0 = yw6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        u29 u29Var = wsVar.f;
                        if (u29Var != null) {
                            u29Var.a(false, true);
                        }
                    }
                    wsVar.a(D0, true, false);
                }
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        j54 j54Var = this.c;
        int i = svb.h6;
        arrayList.add(new swb(j54Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.e, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.e, 196608, new Class[]{ws.class}, new String[]{"addButton"}, (Drawable[]) null, (rwb) null, svb.Fi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        b0();
        d0();
        yt7.f(this.currentAccount).b(this, yt7.a1);
        yt7.f(this.currentAccount).b(this, yt7.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.a1);
        yt7.f(this.currentAccount).n(this, yt7.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ys ysVar = this.b;
        if (ysVar != null) {
            ysVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            j54 j54Var = this.c;
            if (j54Var != null) {
                j54Var.setProgressBarColor(svb.x0(null, svb.h6, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        qg2 qg2Var = this.w;
        if (qg2Var != null) {
            qg2Var.run();
            this.w = null;
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        this.s = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
