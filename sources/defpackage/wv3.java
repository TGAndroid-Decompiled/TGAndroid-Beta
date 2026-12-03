package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class wv3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public wv3(ksb ksbVar) {
        this.a = (byte) 1;
        this.c = ksbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        of6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((ksb) this.c).k0 != null && ((String) this.b) != null && !oj9.c0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        s87 s87Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((zv3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                ksb ksbVar = (ksb) obj;
                ncb ncbVar = ksbVar.m0;
                if (ksbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (ksbVar.w() && ksbVar.a()) {
                            if (!ksbVar.B()) {
                                CharSequence q = ksbVar.q();
                                if (q != null) {
                                    ol.g(q);
                                }
                            }
                            ksbVar.t();
                            ksbVar.e(true);
                            u6f u6fVar = ksbVar.D;
                            if (u6fVar != null) {
                                u6fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!ksbVar.I() && (r = ksbVar.r(ksbVar.W, false)) != null) {
                            ksbVar.u = 0;
                            ksbVar.v = r.length();
                            ksbVar.t();
                            ksbVar.v();
                            ol.r(ncbVar);
                            ol.d3(ncbVar);
                        }
                    } else if (itemId == 3) {
                        if (ksbVar.k0 != null) {
                            String language = of6.D0().y.getLanguage();
                            jt jtVar = ksbVar.k0;
                            CharSequence q2 = ksbVar.q();
                            ncb ncbVar2 = new ncb(this, (byte) 21);
                            o oVar = jtVar.a;
                            o9c.L0(oVar.M, oVar.N, (String) this.b, language, q2, null, ncbVar2);
                        }
                        ksbVar.t();
                    } else if (itemId == 2131296504) {
                        if (ksbVar.w()) {
                            fsb fsbVar = ksbVar.W;
                            if (fsbVar instanceof ld2) {
                                s87Var = ((ld2) fsbVar).getMessageObject();
                            } else {
                                s87Var = null;
                            }
                            if (s87Var != null && ksbVar.q() != null) {
                                ksbVar.H(ksbVar.u, ksbVar.v, s87Var);
                                ksbVar.e(true);
                            }
                        }
                        ksbVar.t();
                    } else if (itemId == 16908320) {
                        ksbVar.C();
                        ksbVar.t();
                    } else if (itemId == 16908322) {
                        ksbVar.G();
                        ksbVar.t();
                    } else {
                        ksbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((zv3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, of6.M0(2131746154, null));
                menu.add(0, 3, 2, of6.M0(2131743597, null));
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
                ((zv3) this.c).F();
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
        ksb ksbVar;
        fsb fsbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((ksb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((ksb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (fsbVar = (ksbVar = (ksb) this.c).W) != null) {
                    CharSequence r = ksbVar.r(fsbVar, false);
                    if (!((ksb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((ksb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        ksb ksbVar2 = (ksb) this.c;
                        if (!ksbVar2.Z && (ksbVar2.u > 0 || ksbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((ksb) this.c) instanceof ln9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    ksb ksbVar3 = (ksb) this.c;
                    if (ksbVar3 instanceof ln9) {
                        try {
                            jsb jsbVar = ksbVar3.C;
                            if (jsbVar != null) {
                                context = jsbVar.getContext();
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
                ksb ksbVar4 = (ksb) this.c;
                if (ksbVar4.k0 != null && ksbVar4.q() != null) {
                    jye.b(((ksb) this.c).q().toString(), new wrb(this, menu), new wrb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public wv3(zv3 zv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = zv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
