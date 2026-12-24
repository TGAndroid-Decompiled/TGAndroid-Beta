package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateNotifySettings;
import org.telegram.ui.ActionBar.e;
public final class wkc extends e {
    public ukc a;
    public uo9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 23));
        this.simpleActionBar.setTitle(xo6.M0(2131747474, null));
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        th3 th3Var = new th3();
        th3Var.C = false;
        th3Var.m = false;
        this.b.setItemAnimator(th3Var);
        this.b.setLayoutManager(new di6());
        uo9 uo9Var2 = this.b;
        ukc ukcVar = new ukc(this);
        this.a = ukcVar;
        uo9Var2.setAdapter(ukcVar);
        this.b.setOnItemClickListener(new tkc(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    public final void g0(int i) {
        w58 w58Var = getNotificationsController().k0;
        w58Var.getClass();
        String p = h58.p(this.c, i, true);
        SharedPreferences.Editor edit = w58Var.b().edit();
        SharedPreferences.Editor remove = edit.remove("notify2_" + p);
        SharedPreferences.Editor remove2 = remove.remove("custom_" + p);
        SharedPreferences.Editor remove3 = remove2.remove("notifyuntil_" + p);
        SharedPreferences.Editor remove4 = remove3.remove("content_preview_" + p);
        SharedPreferences.Editor remove5 = remove4.remove("silent_" + p);
        remove5.remove("stories_" + p).apply();
        TLMethod_account_updateNotifySettings tLMethod_account_updateNotifySettings = new TLMethod_account_updateNotifySettings();
        tLMethod_account_updateNotifySettings.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().m1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        tLMethod_account_updateNotifySettings.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(tLMethod_account_updateNotifySettings, new lj2((byte) 0));
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (!this.isPaused && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new vkc(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new vkc(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new vkc(3, null));
            arrayList2.add(new vkc(4, null));
        }
        arrayList2.add(new vkc(3, null));
        ukc ukcVar = this.a;
        if (ukcVar != null) {
            ukcVar.E(arrayList, arrayList2);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        h0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
