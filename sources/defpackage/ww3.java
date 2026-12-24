package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class ww3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public ww3(czb czbVar) {
        this.a = (byte) 1;
        this.c = czbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        wi6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((czb) this.c).k0 != null && ((String) this.b) != null && !yo9.c0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        fc7 fc7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((zw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                czb czbVar = (czb) obj;
                eyb eybVar = czbVar.m0;
                if (czbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (czbVar.w() && czbVar.a()) {
                            if (!czbVar.B()) {
                                CharSequence q = czbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            czbVar.t();
                            czbVar.e(true);
                            uef uefVar = czbVar.D;
                            if (uefVar != null) {
                                uefVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!czbVar.I() && (r = czbVar.r(czbVar.W, false)) != null) {
                            czbVar.u = 0;
                            czbVar.v = r.length();
                            czbVar.t();
                            czbVar.v();
                            bm.r(eybVar);
                            bm.g3(eybVar);
                        }
                    } else if (itemId == 3) {
                        if (czbVar.k0 != null) {
                            String language = wi6.D0().y.getLanguage();
                            wt wtVar = czbVar.k0;
                            CharSequence q2 = czbVar.q();
                            eyb eybVar2 = new eyb(this, (byte) 2);
                            o oVar = wtVar.a;
                            qgc.N0(oVar.M, oVar.N, (String) this.b, language, q2, null, eybVar2);
                        }
                        czbVar.t();
                    } else if (itemId == 2131296504) {
                        if (czbVar.w()) {
                            xyb xybVar = czbVar.W;
                            if (xybVar instanceof yd2) {
                                fc7Var = ((yd2) xybVar).getMessageObject();
                            } else {
                                fc7Var = null;
                            }
                            if (fc7Var != null && czbVar.q() != null) {
                                czbVar.H(czbVar.u, czbVar.v, fc7Var);
                                czbVar.e(true);
                            }
                        }
                        czbVar.t();
                    } else if (itemId == 16908320) {
                        czbVar.C();
                        czbVar.t();
                    } else if (itemId == 16908322) {
                        czbVar.G();
                        czbVar.t();
                    } else {
                        czbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((zw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, wi6.M0(2131746032, null));
                menu.add(0, 3, 2, wi6.M0(2131743433, null));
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
                ((zw3) this.c).F();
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
        czb czbVar;
        xyb xybVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((czb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((czb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (xybVar = (czbVar = (czb) this.c).W) != null) {
                    CharSequence r = czbVar.r(xybVar, false);
                    if (!((czb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((czb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        czb czbVar2 = (czb) this.c;
                        if (!czbVar2.Z && (czbVar2.u > 0 || czbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((czb) this.c) instanceof vs9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    czb czbVar3 = (czb) this.c;
                    if (czbVar3 instanceof vs9) {
                        try {
                            bzb bzbVar = czbVar3.C;
                            if (bzbVar != null) {
                                context = bzbVar.getContext();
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
                czb czbVar4 = (czb) this.c;
                if (czbVar4.k0 != null && czbVar4.q() != null) {
                    f6f.b(((czb) this.c).q().toString(), new oyb(this, menu), new oyb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public ww3(zw3 zw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = zw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
