package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class xv3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public xv3(lsb lsbVar) {
        this.a = (byte) 1;
        this.c = lsbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        qf6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((lsb) this.c).k0 != null && ((String) this.b) != null && !pj9.c0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        u87 u87Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((aw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                lsb lsbVar = (lsb) obj;
                jcb jcbVar = lsbVar.m0;
                if (lsbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (lsbVar.w() && lsbVar.a()) {
                            if (!lsbVar.B()) {
                                CharSequence q = lsbVar.q();
                                if (q != null) {
                                    pl.g(q);
                                }
                            }
                            lsbVar.t();
                            lsbVar.e(true);
                            u6f u6fVar = lsbVar.D;
                            if (u6fVar != null) {
                                u6fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!lsbVar.I() && (r = lsbVar.r(lsbVar.W, false)) != null) {
                            lsbVar.u = 0;
                            lsbVar.v = r.length();
                            lsbVar.t();
                            lsbVar.v();
                            pl.r(jcbVar);
                            pl.e3(jcbVar);
                        }
                    } else if (itemId == 3) {
                        if (lsbVar.k0 != null) {
                            String language = qf6.D0().y.getLanguage();
                            kt ktVar = lsbVar.k0;
                            CharSequence q2 = lsbVar.q();
                            jcb jcbVar2 = new jcb(this, (byte) 22);
                            o oVar = ktVar.a;
                            p9c.L0(oVar.M, oVar.N, (String) this.b, language, q2, null, jcbVar2);
                        }
                        lsbVar.t();
                    } else if (itemId == 2131296504) {
                        if (lsbVar.w()) {
                            gsb gsbVar = lsbVar.W;
                            if (gsbVar instanceof md2) {
                                u87Var = ((md2) gsbVar).getMessageObject();
                            } else {
                                u87Var = null;
                            }
                            if (u87Var != null && lsbVar.q() != null) {
                                lsbVar.H(lsbVar.u, lsbVar.v, u87Var);
                                lsbVar.e(true);
                            }
                        }
                        lsbVar.t();
                    } else if (itemId == 16908320) {
                        lsbVar.C();
                        lsbVar.t();
                    } else if (itemId == 16908322) {
                        lsbVar.G();
                        lsbVar.t();
                    } else {
                        lsbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((aw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, qf6.M0(2131746154, null));
                menu.add(0, 3, 2, qf6.M0(2131743595, null));
                menu.add(0, 16908320, 3, 17039363);
                menu.add(0, 16908322, 4, 17039371);
                menu.add(0, 16908319, 5, 17039373);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((aw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        lsb lsbVar;
        gsb gsbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((lsb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((lsb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (gsbVar = (lsbVar = (lsb) this.c).W) != null) {
                    CharSequence r = lsbVar.r(gsbVar, false);
                    if (!((lsb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((lsb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        lsb lsbVar2 = (lsb) this.c;
                        if (!lsbVar2.Z && (lsbVar2.u > 0 || lsbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((lsb) this.c) instanceof ln9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    lsb lsbVar3 = (lsb) this.c;
                    if (lsbVar3 instanceof ln9) {
                        try {
                            ksb ksbVar = lsbVar3.C;
                            if (ksbVar != null) {
                                context = ksbVar.getContext();
                            } else {
                                context = a.b;
                            }
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                lsb lsbVar4 = (lsb) this.c;
                if (lsbVar4.k0 != null && lsbVar4.q() != null) {
                    jye.b(((lsb) this.c).q().toString(), new xrb(this, menu), new xrb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public xv3(aw3 aw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = aw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
