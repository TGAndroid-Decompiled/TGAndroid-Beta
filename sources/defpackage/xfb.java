package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.Comparator$CC;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class xfb {
    public static final Comparator X = Comparator$CC.comparingInt(new tn((byte) 20));
    public ouc B;
    public final yl7 K;
    public int N;
    public boolean R;
    public iz S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public final HashSet W;
    public final int a;
    public final igb k;
    public final SharedPreferences l;
    public boolean n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final HashSet t;
    public int u;
    public int v;
    public final qu3 w;
    public String y;
    public final sp6 b = new sp6();
    public final sp6 c = new sp6();
    public int d = 0;
    public final sp6 e = new sp6();
    public LongSparseIntArray f = new LongSparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final sp6 i = new sp6();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final sp6 m = new sp6();
    public final sp6 x = new sp6();
    public boolean z = true;
    public boolean A = true;
    public final HashSet C = new HashSet();
    public final HashSet D = new HashSet();
    public final sp6 E = new sp6();
    public final sp6 F = new sp6();
    public final HashMap[] G = new HashMap[5];
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final b11 J = new b11(this, (byte) 11);
    public final HashSet L = new HashSet();
    public final sp6 M = new sp6();
    public boolean O = false;
    public boolean P = false;
    public long Q = 0;

    public xfb(int i) {
        this.o = "";
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        arrayList.add(new TLObject());
        this.U = false;
        this.V = false;
        this.W = new HashSet();
        this.a = i;
        ?? obj = new Object();
        obj.a = i;
        obj.b = cn7.c0(i);
        this.k = obj;
        SharedPreferences sharedPreferences = mk7.w1(i).d4;
        this.l = sharedPreferences;
        this.o = sharedPreferences.getString("last_stories_state", "");
        this.y = sharedPreferences.getString("last_stories_state_hidden", "");
        this.v = sharedPreferences.getInt("total_stores_hidden", 0);
        this.u = sharedPreferences.getInt("total_stores", 0);
        this.s = sharedPreferences.getBoolean("read_loaded", false);
        this.t = new HashSet(sharedPreferences.getStringSet("unsupported_stories_checked", new HashSet()));
        ouc oucVar = null;
        String string = sharedPreferences.getString("stories_stealth_mode", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                oucVar = ouc.a(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        this.B = oucVar;
        igb igbVar = this.k;
        igbVar.b.a.b(new ufb(igbVar, new cfb(this, (byte) 1), (byte) 4));
        this.K = new yl7(this, i, (byte) 26);
        this.w = new qu3(i);
    }

    public static org.telegram.tgnet.TLRPC.Document B(int r10, org.telegram.tgnet.tl.TL_stories.StoryItem r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfb.B(int, org.telegram.tgnet.tl.TL_stories$StoryItem):org.telegram.tgnet.TLRPC$Document");
    }

    public static boolean F(int i, TLRPC.Document document) {
        String t = pg4.t(null, document);
        int lastIndexOf = t.lastIndexOf(46);
        if (!pg4.I(i).V(t)) {
            File B = pg4.B(4);
            if (lastIndexOf > 0) {
                t = t.substring(0, lastIndexOf);
            }
            if (!new File(B, t.concat(".temp")).exists()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean O(int i, TLRPC.Document document) {
        if (!new File(pg4.B(6), pg4.t(null, document)).exists()) {
            pg4.I(i);
            if (!pg4.M(document, null, true, true).exists()) {
                return false;
            }
        }
        return true;
    }

    public static TL_stories.StoryItem e(TL_stories.StoryItem storyItem, TL_stories.StoryItem storyItem2) {
        if (storyItem2 == null) {
            return storyItem;
        }
        if (storyItem != null && storyItem2.min) {
            storyItem.pinned = storyItem2.pinned;
            storyItem.isPublic = storyItem2.isPublic;
            storyItem.close_friends = storyItem2.close_friends;
            int i = storyItem2.date;
            if (i != 0) {
                storyItem.date = i;
            }
            int i2 = storyItem2.expire_date;
            if (i2 != 0) {
                storyItem.expire_date = i2;
            }
            storyItem.caption = storyItem2.caption;
            storyItem.entities = storyItem2.entities;
            TLRPC.MessageMedia messageMedia = storyItem2.media;
            if (messageMedia != null) {
                storyItem.media = messageMedia;
            }
            return storyItem;
        }
        return storyItem2;
    }

    public static String j0(List list) {
        if (list == null) {
            return "null";
        }
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                str = str + ((TL_stories.StoryItem) list.get(i)).id + "@" + ((TL_stories.StoryItem) list.get(i)).dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public static String k0(ArrayList arrayList) {
        TL_stories.StoryItem storyItem;
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                if (((dc7) arrayList.get(i)).l == null) {
                    str = str + "null";
                } else {
                    str = str + storyItem.id + "@" + storyItem.dialogId;
                }
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public final lfb A(long j, boolean z) {
        sp6 sp6Var = this.F;
        lfb lfbVar = (lfb) sp6Var.f(j);
        if (lfbVar == null && z) {
            lfb lfbVar2 = new lfb(this.a, j, this);
            sp6Var.k(j, lfbVar2);
            return lfbVar2;
        }
        return lfbVar;
    }

    public final int C(boolean z) {
        if (z) {
            if (this.z) {
                return Math.max(1, this.v);
            }
            return this.h.size();
        } else if (this.p) {
            return Math.max(1, this.u);
        } else {
            return this.g.size();
        }
    }

    public final int D(int i, long j) {
        if (j == 0) {
            return 0;
        }
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        if (flcVar == null) {
            return 0;
        }
        if (j == t9f.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return 1;
        }
        int max = Math.max(flcVar.max_read_id, this.f.get(j, 0));
        boolean z = false;
        for (int i2 = 0; i2 < flcVar.stories.size(); i2++) {
            if (flcVar.stories.get(i2).media instanceof TLRPC.TL_messageMediaVideoStream) {
                return 3;
            }
            if ((i == 0 || flcVar.stories.get(i2).id == i) && flcVar.stories.get(i2).id > max) {
                if (flcVar.stories.get(i2).close_friends) {
                    return 2;
                }
                z = true;
            }
        }
        if (P(j) || !z) {
            return 0;
        }
        return 1;
    }

    public final ArrayList E(long j) {
        return (ArrayList) this.b.f(j);
    }

    public final boolean G(long j) {
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        if (flcVar == null) {
            return false;
        }
        for (int size = flcVar.stories.size() - 1; size >= 0; size--) {
            TL_stories.StoryItem storyItem = flcVar.stories.get(size);
            if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H() {
        if (I()) {
            ArrayList arrayList = this.g;
            if (arrayList.isEmpty() || (arrayList.size() == 1 && gj3.n(((flc) arrayList.get(0)).peer) == t9f.h(this.a).n)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        long j = t9f.h(this.a).n;
        flc flcVar = (flc) this.i.f(j);
        if ((flcVar != null && !flcVar.stories.isEmpty()) || !Utilities.y((Collection) this.b.f(j))) {
            return true;
        }
        return false;
    }

    public final boolean J(long j) {
        if (j == 0) {
            return false;
        }
        if (L(j) || P(j)) {
            return true;
        }
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        if (flcVar == null || flcVar.stories.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean K(long j) {
        flc flcVar = (flc) this.i.f(j);
        if (flcVar == null) {
            flcVar = y(j);
        }
        if (flcVar == null) {
            return false;
        }
        if (j == t9f.h(this.a).e() && !Utilities.y((Collection) this.b.f(j))) {
            return true;
        }
        for (int i = 0; i < flcVar.stories.size(); i++) {
            TL_stories.StoryItem storyItem = flcVar.stories.get(i);
            if (storyItem != null && storyItem.id > flcVar.max_read_id) {
                return true;
            }
        }
        return false;
    }

    public final boolean L(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        HashMap hashMap = (HashMap) this.e.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            if (hashMap != null && !hashMap.isEmpty()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean M(ruc rucVar) {
        if (rucVar == null) {
            return false;
        }
        long j = rucVar.user_id;
        sp6 sp6Var = this.M;
        if (sp6Var.d(j)) {
            return ((Boolean) sp6Var.f(rucVar.user_id)).booleanValue();
        }
        if (this.Q == 0) {
            if (!rucVar.blocked_my_stories_from && !rucVar.blocked) {
                return false;
            }
            return true;
        }
        if (!this.L.contains(Long.valueOf(rucVar.user_id)) && !rucVar.blocked_my_stories_from && !rucVar.blocked) {
            return false;
        }
        return true;
    }

    public final boolean N(k2d k2dVar) {
        if (k2dVar != null) {
            if (k2dVar.contact || k2dVar.id == mk7.w1(this.a).r4.u3.f()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean P(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        if (arrayList != null && !arrayList.isEmpty()) {
            return ((wfb) h50.g(1, arrayList)).M;
        }
        return false;
    }

    public final void Q(long j) {
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.C;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Long.valueOf(j));
        ug4.b("StoriesController loadAllStoriesForDialog " + j);
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = mk7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ww2(this, j, (byte) 8));
    }

    public final void R() {
        if (this.P || this.O) {
            return;
        }
        this.P = true;
        ?? tLMethod = new TLMethod();
        tLMethod.my_stories_from = true;
        tLMethod.offset = this.L.size();
        tLMethod.limit = 25;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new afb(this, (byte) 1));
    }

    public final void S(boolean z) {
        String str;
        boolean z2;
        if (z) {
            if (this.r) {
                return;
            }
        } else if (this.q) {
            return;
        }
        if (!this.n) {
            boolean z3 = true;
            if (z) {
                this.r = true;
            } else {
                this.q = true;
            }
            ?? tLMethod = new TLMethod();
            if (z) {
                str = this.y;
                z2 = this.z;
            } else {
                str = this.o;
                z2 = this.p;
            }
            if (!TextUtils.isEmpty(str)) {
                tLMethod.state = str;
            }
            if (z2 && !TextUtils.isEmpty(str)) {
                tLMethod.next = true;
            } else {
                z3 = false;
            }
            tLMethod.hidden = z;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ffb(this, z, (fde) tLMethod, z3));
        }
    }

    public final void T() {
        if (!this.U && !this.V) {
            this.U = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new r0e((byte) 8), new afb(this, (byte) 0));
        }
    }

    public final void U(final flc flcVar, final boolean z) {
        int i;
        if (flcVar != null) {
            final long n = gj3.n(flcVar.peer);
            if (z) {
                i = -1;
            } else {
                i = 1;
            }
            final long j = n * i;
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.D;
            if (!hashSet.contains(valueOf)) {
                ArrayList<Integer> arrayList = null;
                for (int i2 = 0; i2 < flcVar.stories.size(); i2++) {
                    if (flcVar.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped) {
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        arrayList.add(Integer.valueOf(flcVar.stories.get(i2).id));
                    }
                    if (arrayList != null && arrayList.size() > 14) {
                        break;
                    }
                }
                if (arrayList != null) {
                    hashSet.add(Long.valueOf(j));
                    kde kdeVar = new kde();
                    kdeVar.id = arrayList;
                    int i3 = this.a;
                    kdeVar.peer = mk7.w1(i3).n1(n);
                    ConnectionsManager.getInstance(i3).sendRequest(kdeVar, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            nm.h3(new dg4(xfb.this, j, z, flcVar, n, tLObject));
                        }
                    });
                }
            }
        }
    }

    public final void V() {
        if (this.A) {
            this.n = true;
            cfb cfbVar = new cfb(this, (byte) 2);
            igb igbVar = this.k;
            igbVar.b.a.b(new ufb(igbVar, cfbVar, (byte) 6));
        } else {
            S(false);
            S(true);
        }
        this.A = false;
    }

    public final void W(int i, long j) {
        nm.h3(new hz1(this, j, i, (byte) 8));
    }

    public final boolean X(flc flcVar, TL_stories.StoryItem storyItem, boolean z) {
        if (storyItem != null && flcVar != null) {
            long n = gj3.n(flcVar.peer);
            if (storyItem.justUploaded) {
                storyItem.justUploaded = false;
            }
            int i = this.f.get(n);
            int max = Math.max(flcVar.max_read_id, Math.max(i, storyItem.id));
            int i2 = this.a;
            dz7.o0.b(new uy7(dz7.n(i2), n, max, (byte) 1));
            flcVar.max_read_id = max;
            this.f.put(n, max);
            if (max > i) {
                if (!z) {
                    this.k.i(max, n);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(i2).n1(n);
                tLMethod.max_id = storyItem.id;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
                ex7.f(i2).k(ex7.O5, new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void Y(long j, TL_stories.StoryItem storyItem) {
        boolean z;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem.attachPath == null) {
            int i = this.a;
            if (bu3.q(i).f()) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia != null && dc7.Y4(jmd.a(messageMedia))) {
                    z = true;
                } else {
                    z = false;
                }
                storyItem.dialogId = j;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (z) {
                    TLRPC.PhotoSize y = pg4.y(jmd.a(messageMedia2).thumbs, 1000, false, null, false);
                    pg4.I(i).a0(B(i, storyItem), storyItem, 0, 1);
                    pg4.I(i).Y(au5.c(y, jmd.a(storyItem.media)), storyItem, "jpg", 0, 1);
                } else {
                    if (messageMedia2 == null) {
                        photo = null;
                    } else {
                        photo = messageMedia2.photo;
                    }
                    if (photo != null && (arrayList = photo.sizes) != null) {
                        pg4.I(i).Y(au5.i(pg4.y(arrayList, Integer.MAX_VALUE, false, null, false), photo), storyItem, "jpg", 0, 1);
                    }
                }
                if (storyItem.media_areas != null) {
                    for (int i2 = 0; i2 < Math.min(2, storyItem.media_areas.size()); i2++) {
                        if (storyItem.media_areas.get(i2) instanceof wdc) {
                            af9 e = af9.e(((wdc) storyItem.media_areas.get(i2)).reaction);
                            if (e.f != null) {
                                lsb lsbVar = (lsb) zz6.e0(i).r.get(e.f);
                                if (lsbVar != null) {
                                    pg4.I(i).a0(lsbVar.select_animation, e, 0, 0);
                                }
                            } else {
                                cn cnVar = new cn(1, i, e.g);
                                cnVar.m = true;
                                cnVar.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Z(flc flcVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= flcVar.stories.size()) {
                break;
            } else if (flcVar.stories.get(i2).id > flcVar.max_read_id) {
                i = i2;
                break;
            } else {
                i2++;
            }
        }
        if (!flcVar.stories.isEmpty()) {
            long n = gj3.n(flcVar.peer);
            Y(n, flcVar.stories.get(i));
            if (i > 0) {
                Y(n, flcVar.stories.get(i - 1));
            }
            if (i < flcVar.stories.size() - 1) {
                Y(n, flcVar.stories.get(i + 1));
            }
        }
    }

    public final void a(int i, long j, ArrayList arrayList) {
        lfb A = A(j, true);
        A.getClass();
        xfb xfbVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = mk7.w1(i2).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.add_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            tLMethod.add_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                storyItem.albums = arrayList3;
                arrayList3.add(Integer.valueOf(i));
            } else if (!arrayList2.contains(Integer.valueOf(i))) {
                storyItem.albums.add(Integer.valueOf(i));
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
        pfb z = xfbVar.z(0, i, A.b, false);
        if (z != null) {
            z.D(arrayList, true);
        }
        ArrayList arrayList4 = A.h;
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            pfb z2 = xfbVar.z(0, ((qfb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.add_stories, false);
            }
        }
    }

    public final void a0(jkd jkdVar, boolean z, boolean z2, boolean z3) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.h;
        ArrayList arrayList4 = this.g;
        if (!z3) {
            if (!z) {
                arrayList4.clear();
            } else {
                arrayList3.clear();
            }
        }
        if (z21.a) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < jkdVar.peer_stories.size(); i++) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(gj3.n(jkdVar.peer_stories.get(i).peer));
            }
            ug4.b("StoriesController cache=" + z2 + " hidden=" + z + " processAllStoriesResponse {" + ((Object) sb) + "}");
        }
        int i2 = this.a;
        mk7.w1(i2).o4(jkdVar.users, z2);
        mk7.w1(i2).h4(jkdVar.chats, z2);
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        for (int i3 = 0; i3 < jkdVar.peer_stories.size(); i3++) {
            flc flcVar = jkdVar.peer_stories.get(i3);
            long n = gj3.n(flcVar.peer);
            int i4 = 0;
            while (true) {
                int size = flcVar.stories.size();
                arrayList = flcVar.stories;
                if (i4 >= size) {
                    break;
                }
                TL_stories.StoryItem storyItem = arrayList.get(i4);
                if ((storyItem instanceof TL_stories.TL_storyItemDeleted) || ((storyItem instanceof TL_stories.TL_storyItem) && currentTime > storyItem.expire_date && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream))) {
                    dz7.o0.b(new uy7(dz7.n(i2), n, storyItem.id, (byte) 0));
                    flcVar.stories.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (!arrayList.isEmpty()) {
                d0(n, flcVar);
                for (int i5 = 0; i5 < 2; i5++) {
                    if (i5 == 0) {
                        arrayList2 = arrayList3;
                    } else {
                        arrayList2 = arrayList4;
                    }
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            break;
                        } else if (gj3.n(((flc) arrayList2.get(i6)).peer) == n) {
                            arrayList2.remove(i6);
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
                if (n > 0) {
                    k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        if (b2.stories_hidden) {
                            d(flcVar);
                        } else {
                            arrayList4.add(flcVar);
                            Z(flcVar);
                        }
                    }
                } else {
                    bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        if (O0.stories_hidden) {
                            d(flcVar);
                        } else {
                            arrayList4.add(flcVar);
                            Z(flcVar);
                        }
                    }
                }
            } else {
                this.i.l(n);
            }
        }
        if (!z2) {
            ArrayList<flc> arrayList5 = jkdVar.peer_stories;
            sd sdVar = new sd((byte) 10);
            igb igbVar = this.k;
            igbVar.b.a.b(new a67(igbVar, arrayList5, z3, z, sdVar, (byte) 6));
        }
        yl7 yl7Var = this.K;
        nm.r(yl7Var);
        yl7Var.run();
    }

    public final void b(int i, long j, TL_stories.StoryItem storyItem) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        a(i, j, arrayList);
    }

    public final void b0(e1d e1dVar) {
        k2d k2dVar;
        if (e1dVar.story == null) {
            return;
        }
        long n = gj3.n(e1dVar.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i == 0) {
            ug4.b("StoriesController can't update story dialogId == 0");
            return;
        }
        igb igbVar = this.k;
        if (i > 0) {
            k2dVar = mk7.w1(this.a).b2(Long.valueOf(n));
            if (k2dVar != null && (N(k2dVar) || k2dVar.self)) {
                igbVar.b.a.b(new ufb(igbVar, e1dVar, (byte) 8));
            }
        } else {
            igbVar.b.a.b(new ufb(igbVar, e1dVar, (byte) 8));
            k2dVar = null;
        }
        nm.h3(new hb9(this, n, e1dVar, k2dVar, (byte) 10));
    }

    public final void c(long j, wfb wfbVar, sp6 sp6Var, boolean z) {
        ArrayList arrayList = (ArrayList) sp6Var.f(j);
        if (z && (arrayList == null || arrayList.isEmpty())) {
            this.d = 0;
        }
        if (arrayList == null) {
            arrayList = zt6.s(sp6Var, j);
        }
        arrayList.add(wfbVar);
    }

    public final void c0(long j, flc flcVar) {
        d0(j, flcVar);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        igb igbVar = this.k;
        int i2 = this.a;
        if (i > 0) {
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
            if (N(b2) || b2.self) {
                igbVar.b.a.b(new hgb(igbVar, flcVar, (byte) 1));
            }
        } else if (qe2.j0(mk7.w1(i2).O0(Long.valueOf(-j)))) {
            igbVar.b.a.b(new hgb(igbVar, flcVar, (byte) 1));
        }
    }

    public final void d(flc flcVar) {
        ArrayList arrayList;
        long n = gj3.n(flcVar.peer);
        int i = this.a;
        if (n == t9f.h(i).e()) {
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (gj3.n(((flc) arrayList.get(i2)).peer) == n) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            arrayList.add(flcVar);
        }
        mk7.w1(i).B();
    }

    public final void d0(long j, flc flcVar) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList<TL_stories.StoryItem> arrayList2;
        sp6 sp6Var = this.i;
        flc flcVar2 = (flc) sp6Var.f(j);
        if (flcVar2 != null && (arrayList = flcVar2.stories) != null && !arrayList.isEmpty() && flcVar != null && (arrayList2 = flcVar.stories) != null && !arrayList2.isEmpty()) {
            for (int i = 0; i < flcVar.stories.size(); i++) {
                if (flcVar.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = flcVar.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= flcVar2.stories.size()) {
                            break;
                        }
                        if (flcVar2.stories.get(i3).id == i2 && (flcVar2.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            flcVar.stories.set(i, flcVar2.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        sp6Var.k(j, flcVar);
    }

    public final void e0(int i, long j, ArrayList arrayList) {
        lfb A = A(j, true);
        A.getClass();
        xfb xfbVar = A.j;
        ?? tLMethod = new TLMethod();
        int i2 = A.a;
        tLMethod.peer = mk7.w1(i2).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.delete_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            tLMethod.delete_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 != null) {
                arrayList2.remove(Integer.valueOf(i));
                if (storyItem.albums.isEmpty()) {
                    storyItem.albums = null;
                }
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, null);
        pfb z = xfbVar.z(0, i, A.b, false);
        if (z != null) {
            z.A(arrayList);
        }
        ArrayList arrayList3 = A.h;
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            pfb z2 = xfbVar.z(0, ((qfb) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, tLMethod.delete_stories, true);
            }
        }
    }

    public final void f(flc flcVar) {
        bxb O0;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        long n = gj3.n(flcVar.peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        k2d k2dVar = null;
        int i2 = this.a;
        if (i > 0) {
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
            if (b2 == null) {
                ug4.b("StoriesController can't apply story user == null");
                return;
            } else {
                k2dVar = b2;
                O0 = null;
            }
        } else {
            O0 = mk7.w1(i2).O0(Long.valueOf(-n));
            if (O0 == null) {
                ug4.b("StoriesController can't apply story chat == null");
                return;
            }
        }
        int i3 = 0;
        while (true) {
            arrayList = this.g;
            z = true;
            if (i3 < arrayList.size()) {
                if (gj3.n(((flc) arrayList.get(i3)).peer) == n) {
                    arrayList.remove(i3);
                    z2 = true;
                    break;
                }
                i3++;
            } else {
                z2 = false;
                break;
            }
        }
        int i4 = 0;
        while (true) {
            arrayList2 = this.h;
            if (i4 >= arrayList2.size()) {
                break;
            } else if (gj3.n(((flc) arrayList2.get(i4)).peer) == n) {
                arrayList2.remove(i4);
                z2 = true;
                break;
            } else {
                i4++;
            }
        }
        if ((k2dVar == null || !k2dVar.stories_hidden) && (O0 == null || !O0.stories_hidden)) {
            z = false;
        }
        if (z21.a) {
            ug4.b("StoriesController move user stories to first hidden=" + z + " did=" + n);
        }
        if (z) {
            arrayList2.add(0, flcVar);
        } else {
            arrayList.add(0, flcVar);
        }
        if (!z2) {
            Q(n);
        }
        mk7.w1(i2).B();
    }

    public final void f0(int i, long j, ubf ubfVar) {
        flc x = x(j);
        if (x != null) {
            for (int i2 = 0; i2 < x.stories.size(); i2++) {
                if (x.stories.get(i2).id == i && !(x.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped)) {
                    ubfVar.a(x.stories.get(i2));
                    return;
                }
            }
        }
        long j2 = (i + j) << 12;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.E.f(j2);
        if (storyItem != null) {
            ubfVar.a(storyItem);
            return;
        }
        kde kdeVar = new kde();
        kdeVar.id.add(Integer.valueOf(i));
        int i3 = this.a;
        kdeVar.peer = mk7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(kdeVar, new hfb(this, j2, ubfVar));
    }

    public final boolean g(long j) {
        bxb O0;
        if (j >= 0 || (O0 = mk7.w1(this.a).O0(Long.valueOf(-j))) == null) {
            return false;
        }
        if (!O0.creator) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights = O0.admin_rights;
            if (tL_chatAdminRights == null || !tL_chatAdminRights.edit_stories) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void g0(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.j;
        if (z) {
            longSparseIntArray.put(j, 1);
        } else {
            longSparseIntArray.delete(j);
        }
    }

    public final boolean h(long j) {
        if (t9f.h(this.a).e() != j && !g(j)) {
            return false;
        }
        return true;
    }

    public final void h0(ouc oucVar) {
        this.B = oucVar;
        int i = this.a;
        ex7.f(i).k(ex7.M5, new Object[0]);
        SharedPreferences.Editor edit = mk7.w1(i).d4.edit();
        if (oucVar == null) {
            edit.remove("stories_stealth_mode").apply();
            return;
        }
        SerializedData serializedData = new SerializedData(oucVar.getObjectSize());
        oucVar.serializeToStream(serializedData);
        edit.putString("stories_stealth_mode", Utilities.f(serializedData.toByteArray())).apply();
    }

    public final boolean i(long j) {
        k2d b2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i < 0) {
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
            if (O0 == null || !qe2.R(O0)) {
                return false;
            }
            if (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_stories)) {
                return true;
            }
            return false;
        } else if (i > 0 && (b2 = mk7.w1(i2).b2(Long.valueOf(j))) != null && b2.bot && b2.bot_can_edit) {
            return true;
        } else {
            return false;
        }
    }

    public final void i0(long j, TL_stories.StoryItem storyItem, af9 af9Var) {
        if (storyItem == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.story_id = storyItem.id;
        int i = this.a;
        tLMethod.peer = mk7.w1(i).n1(j);
        if (af9Var == null) {
            tLMethod.reaction = new TLRPC.TL_reactionEmpty();
            storyItem.flags &= -32769;
            storyItem.sent_reaction = null;
        } else if (af9Var.g != 0) {
            TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
            tL_reactionCustomEmoji.document_id = af9Var.g;
            tLMethod.reaction = tL_reactionCustomEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionCustomEmoji;
        } else if (af9Var.f != null) {
            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
            tL_reactionEmoji.emoticon = af9Var.f;
            tLMethod.reaction = tL_reactionEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionEmoji;
        }
        s0(j, storyItem, false);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new bg1((byte) 2));
    }

    public final void j(long j, ubf ubfVar, boolean z, ule uleVar) {
        ?? tLMethod = new TLMethod();
        int i = this.a;
        tLMethod.peer = mk7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ju0(this, z, j, ubfVar, uleVar, (byte) 4), 1024);
    }

    public final void k(flc flcVar) {
        if (flcVar != null && flcVar.stories != null) {
            int i = 0;
            while (i < flcVar.stories.size()) {
                if (mgb.w(this.a, flcVar.stories.get(i))) {
                    flcVar.stories.remove(i);
                    i--;
                }
                i++;
            }
            flcVar.checkedExpired = true;
        }
    }

    public final void l(ArrayList arrayList) {
        int i;
        ArrayList<TL_stories.StoryItem> arrayList2;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int size = arrayList.size();
            i = this.a;
            if (i2 >= size) {
                break;
            }
            flc flcVar = (flc) arrayList.get(i2);
            long n = gj3.n(flcVar.peer);
            int i3 = 0;
            while (true) {
                int size2 = flcVar.stories.size();
                arrayList2 = flcVar.stories;
                if (i3 >= size2) {
                    break;
                }
                if (mgb.w(i, arrayList2.get(i3))) {
                    flcVar.stories.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (arrayList2.isEmpty() && !L(n)) {
                this.i.l(n);
                arrayList.remove(flcVar);
                z = true;
            }
            i2++;
        }
        if (z) {
            ex7.f(i).k(ex7.E5, new Object[0]);
        }
    }

    public final void l0(long j, boolean z, boolean z2) {
        flc flcVar;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.g;
        if (z) {
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (gj3.n(((flc) arrayList.get(i)).peer) == j) {
                    flcVar = (flc) arrayList.remove(i);
                    break;
                }
                i++;
            } else {
                flcVar = null;
                break;
            }
        }
        if (flcVar != null) {
            int i2 = 0;
            while (true) {
                if (i2 < arrayList2.size()) {
                    if (gj3.n(((flc) arrayList2.get(i2)).peer) == j) {
                        break;
                    }
                    i2++;
                } else {
                    arrayList2.add(0, flcVar);
                    yl7 yl7Var = this.K;
                    nm.r(yl7Var);
                    yl7Var.run();
                    break;
                }
            }
        }
        int i3 = this.a;
        ex7.f(i3).k(ex7.E5, new Object[0]);
        mk7.w1(i3).B();
        if (z2) {
            if (j >= 0) {
                k2d b2 = mk7.w1(i3).b2(Long.valueOf(j));
                b2.stories_hidden = z;
                cn7.c0(i3).s1(Collections.singletonList(b2), null, false, true);
                mk7.w1(i3).n4(b2, false, false);
            } else {
                bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j));
                O0.stories_hidden = z;
                cn7.c0(i3).s1(null, Collections.singletonList(O0), false, true);
                mk7.w1(i3).f4(O0, false);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.peer = mk7.w1(i3).n1(j);
            tLMethod.hidden = z;
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new bg1((byte) 2));
        }
    }

    public final boolean m(org.telegram.tgnet.TLRPC.TL_error r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfb.m(org.telegram.tgnet.TLRPC$TL_error):boolean");
    }

    public final void m0(long j, boolean z, boolean z2) {
        TLMethod<?> tLMethod;
        int i = this.a;
        g8c n1 = mk7.w1(i).n1(j);
        if (n1 instanceof o8c) {
            return;
        }
        this.M.k(j, Boolean.valueOf(z));
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf) != z) {
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.N++;
            } else {
                hashSet.remove(Long.valueOf(j));
                this.N--;
            }
        }
        if (z2) {
            if (z) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.my_stories_from = true;
                tLMethod2.id = n1;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.my_stories_from = true;
                tLMethod3.id = n1;
                tLMethod = tLMethod3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
        }
        ex7.f(i).k(ex7.d3, new Object[0]);
    }

    public final iz n() {
        int f;
        int size;
        ArrayList<TL_stories.StoryItem> arrayList;
        int i = this.a;
        if (t9f.h(i).p()) {
            f = mk7.w1(i).r4.O1.f();
        } else {
            f = mk7.w1(i).r4.N1.f();
        }
        ArrayList arrayList2 = (ArrayList) this.c.f(t9f.h(i).e());
        if (arrayList2 == null) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        flc x = x(t9f.h(i).e());
        if (x != null && (arrayList = x.stories) != null) {
            size += arrayList.size();
        }
        if (size >= f) {
            return new iz(1, 0, 0L);
        }
        if (this.R) {
            return this.S;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(i).n1(t9f.h(i).e());
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new afb(this, (byte) 5), 1024);
        return null;
    }

    public final void n0(long j, List list) {
        ArrayList arrayList;
        StringBuilder o = nu8.o(j, "updateDeletedStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        ug4.b(o.toString());
        pfb z = z(0, -1, j, false);
        pfb z2 = z(1, -1, j, false);
        if (z != null) {
            z.A(list);
        }
        if (z2 != null) {
            z2.A(list);
        }
        int i = 0;
        lfb A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pfb z3 = z(0, ((qfb) obj).a, j, false);
                if (z3 != null) {
                    z3.A(list);
                }
            }
        }
    }

    public final void o(int i, long j) {
        String str = "240:" + j + ":" + i;
        HashSet hashSet = this.W;
        if (hashSet.contains(str) || this.t.contains(str)) {
            return;
        }
        hashSet.add(str);
        kde kdeVar = new kde();
        int i2 = this.a;
        kdeVar.peer = mk7.w1(i2).n1(j);
        kdeVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(kdeVar, new yh(this, i, str, j, (byte) 8));
    }

    public final void o0(long j, List list, boolean z) {
        flc flcVar;
        boolean z2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            l2d c2 = mk7.w1(i2).c2(j);
            if (c2 != null) {
                if (c2.stories == null) {
                    if (z) {
                        flc flcVar2 = new flc();
                        c2.stories = flcVar2;
                        flcVar2.peer = mk7.w1(i2).C1(j);
                        c2.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                flcVar = c2.stories;
            } else {
                return;
            }
        } else {
            dxb P0 = mk7.w1(i2).P0(-j);
            if (P0 != null) {
                if (P0.stories == null) {
                    if (z) {
                        flc flcVar3 = new flc();
                        P0.stories = flcVar3;
                        flcVar3.peer = mk7.w1(i2).C1(j);
                        P0.stories.max_read_id = w(j);
                    } else {
                        return;
                    }
                }
                flcVar = P0.stories;
            } else {
                return;
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) list.get(i3);
            int i4 = 0;
            while (true) {
                if (i4 < flcVar.stories.size()) {
                    if (flcVar.stories.get(i4).id == storyItem.id) {
                        boolean z3 = storyItem instanceof TL_stories.TL_storyItemDeleted;
                        ArrayList<TL_stories.StoryItem> arrayList = flcVar.stories;
                        z2 = true;
                        if (z3) {
                            arrayList.remove(i4);
                        } else {
                            TL_stories.StoryItem storyItem2 = arrayList.get(i4);
                            storyItem = e(storyItem2, storyItem);
                            flcVar.stories.set(i4, storyItem);
                            if (storyItem.attachPath == null) {
                                storyItem.attachPath = storyItem2.attachPath;
                            }
                            if (storyItem.firstFramePath == null) {
                                storyItem.firstFramePath = storyItem2.firstFramePath;
                            }
                            h50.q(storyItem.id, new StringBuilder("StoriesController update story for full peer storyId="));
                        }
                    } else {
                        i4++;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (!z2) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    h50.q(storyItem.id, new StringBuilder("StoriesController story is not found, but already deleted storyId="));
                } else if (z) {
                    h50.q(storyItem.id, new StringBuilder("StoriesController add new story for full peer storyId="));
                    flcVar.stories.add(storyItem);
                    flcVar.checkedExpired = false;
                }
            }
        }
    }

    public final void p() {
        this.s = false;
        this.y = "";
        this.o = "";
        this.l.edit().putBoolean("stories_loaded", false).remove("last_stories_state").putBoolean("stories_loaded_hidden", false).remove("last_stories_state_hidden").putBoolean("read_loaded", false).apply();
        qu3 qu3Var = this.w;
        Objects.requireNonNull(qu3Var);
        nm.h3(new qwa(qu3Var, (byte) 22));
        V();
        if (this.s) {
            return;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(new r0e((byte) 7), new afb(this, (byte) 4));
    }

    public final void p0(long j, flc flcVar) {
        flc flcVar2;
        if (flcVar != null && (flcVar2 = (flc) this.i.f(j)) != null) {
            ug4.b("StoriesController update stories from full peer " + j);
            for (int i = 0; i < flcVar2.stories.size(); i++) {
                if (flcVar2.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = flcVar2.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= flcVar.stories.size()) {
                            break;
                        }
                        if (flcVar.stories.get(i3).id == i2 && (flcVar.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            flcVar2.stories.set(i, flcVar.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public final void q(long j, String str, ubf ubfVar) {
        lfb A = A(j, true);
        int i = A.a;
        if (A.i) {
            return;
        }
        A.i = true;
        ?? tLMethod = new TLMethod();
        tLMethod.stories = new ArrayList<>();
        tLMethod.peer = mk7.w1(i).n1(A.b);
        tLMethod.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sua(A, ubfVar, (byte) 14));
    }

    public final void q0(long j, List list, boolean z) {
        ArrayList arrayList;
        StringBuilder o = nu8.o(j, "updateStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        ug4.b(o.toString());
        pfb z2 = z(0, -1, j, false);
        pfb z3 = z(1, -1, j, false);
        if (z2 != null) {
            z2.D(list, z);
        }
        if (z3 != null) {
            z3.D(list, z);
        }
        ArrayList arrayList2 = this.I;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((kfb) obj).D(list, z);
        }
        lfb A = A(j, false);
        if (A != null && (arrayList = A.h) != null) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                pfb z4 = z(0, ((qfb) obj2).a, j, false);
                if (z4 != null) {
                    z4.D(list, z);
                }
            }
        }
    }

    public final void r(ArrayList arrayList, long j) {
        dxb P0;
        flc flcVar;
        l2d c2;
        ade adeVar = new ade();
        int i = this.a;
        adeVar.peer = mk7.w1(i).n1(j);
        sp6 sp6Var = this.i;
        flc flcVar2 = (flc) sp6Var.f(j);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                if (flcVar2 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= flcVar2.stories.size()) {
                            break;
                        } else if (flcVar2.stories.get(i3).id == storyItem.id) {
                            flcVar2.stories.remove(i3);
                            if (flcVar2.stories.isEmpty()) {
                                sp6Var.l(j);
                            }
                        } else {
                            i3++;
                        }
                    }
                }
                adeVar.id.add(Integer.valueOf(storyItem.id));
            }
        }
        if (j < 0 ? !((P0 = mk7.w1(i).P0(-j)) == null || (flcVar = P0.stories) == null) : !((c2 = mk7.w1(i).c2(j)) == null || (flcVar = c2.stories) == null)) {
            flcVar2 = flcVar;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i4);
            if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && flcVar2 != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= flcVar2.stories.size()) {
                        break;
                    } else if (flcVar2.stories.get(i5).id == storyItem2.id) {
                        flcVar2.stories.remove(i5);
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(adeVar, new afb(this, (byte) 2));
        n0(j, arrayList);
        ArrayList<Integer> arrayList2 = adeVar.id;
        igb igbVar = this.k;
        igbVar.b.a.b(new l3a(igbVar, arrayList2, j, (byte) 9));
        ex7.f(i).k(ex7.E5, new Object[0]);
    }

    public final void r0(long j, ArrayList arrayList, boolean z, xw1 xw1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.id = new ArrayList<>();
        flc x = x(j);
        for (int i = 0; i < arrayList.size(); i++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                storyItem.pinned = z;
                tLMethod.id.add(Integer.valueOf(storyItem.id));
                if (x != null) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == storyItem.id) {
                            x.stories.get(i2).pinned = z;
                            this.k.k(j, storyItem);
                        }
                    }
                }
            }
        }
        ug4.b("StoriesController updateStoriesPinned");
        q0(j, arrayList, false);
        o0(j, arrayList, false);
        tLMethod.pinned = z;
        int i3 = this.a;
        tLMethod.peer = mk7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new dra(xw1Var, (byte) 6));
    }

    public final wfb s(long j, TL_stories.StoryItem storyItem) {
        HashMap hashMap = (HashMap) this.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            return (wfb) hashMap.get(Integer.valueOf(storyItem.id));
        }
        return null;
    }

    public final void s0(long j, TL_stories.StoryItem storyItem, boolean z) {
        String str;
        StringBuilder o = nu8.o(j, "StoriesController updateStoryItem ", " ");
        if (storyItem == null) {
            str = "null";
        } else {
            str = storyItem.id + "@" + storyItem.dialogId;
        }
        o.append(str);
        ug4.b(o.toString());
        q0(j, Collections.singletonList(storyItem), z);
        this.k.k(j, storyItem);
        o0(j, Collections.singletonList(storyItem), false);
    }

    public final TL_stories.StoryItem t(int i, long j) {
        flc flcVar = (flc) this.i.f(j);
        if (flcVar != null) {
            for (int i2 = 0; i2 < flcVar.stories.size(); i2++) {
                if (flcVar.stories.get(i2).id == i) {
                    return flcVar.stories.get(i2);
                }
            }
            return null;
        }
        return null;
    }

    public final void t0(long j, int i, TLRPC.Reaction reaction) {
        TL_stories.StoryItem t = t(i, j);
        if (t != null) {
            t.sent_reaction = reaction;
            int i2 = t.flags;
            if (reaction != null) {
                t.flags = i2 | 32768;
            } else {
                t.flags = i2 & (-32769);
            }
            s0(j, t, false);
        }
    }

    public final void u(ArrayList arrayList) {
        boolean z;
        k2d b2;
        int i = 0;
        while (i < arrayList.size()) {
            flc flcVar = (flc) arrayList.get(i);
            long n = gj3.n(flcVar.peer);
            if (n > 0 && (b2 = mk7.w1(this.a).b2(Long.valueOf(n))) != null && !N(b2)) {
                arrayList.remove(i);
                i--;
                z = true;
            } else {
                z = false;
            }
            int i2 = 0;
            while (i2 < flcVar.stories.size()) {
                if (flcVar.stories.get(i2) instanceof TL_stories.TL_storyItemDeleted) {
                    flcVar.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (!z && flcVar.stories.isEmpty() && !L(n)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final String v(int i, long j) {
        qfb b;
        lfb A = A(j, false);
        if (A != null && (b = A.b(i)) != null) {
            return b.b;
        }
        return null;
    }

    public final int w(long j) {
        flc x = x(j);
        if (x == null) {
            x = y(j);
        }
        if (x != null) {
            return Math.max(x.max_read_id, this.f.get(j, 0));
        }
        return this.f.get(j, 0);
    }

    public final flc x(long j) {
        return (flc) this.i.f(j);
    }

    public final flc y(long j) {
        flc flcVar;
        flc flcVar2;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i > 0) {
            l2d c2 = mk7.w1(i2).c2(j);
            if (c2 != null && (flcVar2 = c2.stories) != null && !flcVar2.checkedExpired) {
                k(flcVar2);
            }
            if (c2 == null) {
                return null;
            }
            return c2.stories;
        }
        dxb P0 = mk7.w1(i2).P0(-j);
        if (P0 != null && (flcVar = P0.stories) != null && !flcVar.checkedExpired) {
            k(flcVar);
        }
        if (P0 == null) {
            return null;
        }
        return P0.stories;
    }

    public final pfb z(int i, int i2, long j, boolean z) {
        if (i == 0 && i2 > 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.H;
            HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(Long.valueOf(j), hashMap2);
            }
            HashMap hashMap3 = hashMap2;
            pfb pfbVar = (pfb) hashMap3.get(Integer.valueOf(i2));
            if (pfbVar == null && z) {
                pfb pfbVar2 = new pfb(this.a, j, i, i2, new cfb(this, (byte) 0));
                hashMap3.put(Integer.valueOf(i2), pfbVar2);
                return pfbVar2;
            }
            return pfbVar;
        }
        HashMap[] hashMapArr = this.G;
        if (hashMapArr[i] == null) {
            hashMapArr[i] = new HashMap();
        }
        pfb pfbVar3 = (pfb) hashMapArr[i].get(Long.valueOf(j));
        if (pfbVar3 == null && z) {
            if (i == 4) {
                HashMap hashMap4 = hashMapArr[i];
                Long valueOf2 = Long.valueOf(j);
                jfb jfbVar = new jfb(this.a, j, null, new cfb(this, (byte) 0));
                hashMap4.put(valueOf2, jfbVar);
                return jfbVar;
            }
            HashMap hashMap5 = hashMapArr[i];
            Long valueOf3 = Long.valueOf(j);
            pfb pfbVar4 = new pfb(this.a, j, i, i2, new cfb(this, (byte) 0));
            hashMap5.put(valueOf3, pfbVar4);
            return pfbVar4;
        }
        return pfbVar3;
    }
}
