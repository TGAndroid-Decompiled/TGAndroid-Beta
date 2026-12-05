package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class yv3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public yv3(ytb ytbVar) {
        this.a = (byte) 1;
        this.c = ytbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        ag6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((ytb) this.c).k0 != null && ((String) this.b) != null && !vk9.c0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        e97 e97Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((bw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                ytb ytbVar = (ytb) obj;
                icb icbVar = ytbVar.m0;
                if (ytbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (ytbVar.w() && ytbVar.a()) {
                            if (!ytbVar.B()) {
                                CharSequence q = ytbVar.q();
                                if (q != null) {
                                    pl.g(q);
                                }
                            }
                            ytbVar.t();
                            ytbVar.e(true);
                            o8f o8fVar = ytbVar.D;
                            if (o8fVar != null) {
                                o8fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!ytbVar.I() && (r = ytbVar.r(ytbVar.W, false)) != null) {
                            ytbVar.u = 0;
                            ytbVar.v = r.length();
                            ytbVar.t();
                            ytbVar.v();
                            pl.r(icbVar);
                            pl.e3(icbVar);
                        }
                    } else if (itemId == 3) {
                        if (ytbVar.k0 != null) {
                            String language = ag6.D0().y.getLanguage();
                            kt ktVar = ytbVar.k0;
                            CharSequence q2 = ytbVar.q();
                            icb icbVar2 = new icb(this, (byte) 27);
                            o oVar = ktVar.a;
                            dbc.M0(oVar.M, oVar.N, (String) this.b, language, q2, null, icbVar2);
                        }
                        ytbVar.t();
                    } else if (itemId == 2131296504) {
                        if (ytbVar.w()) {
                            ttb ttbVar = ytbVar.W;
                            if (ttbVar instanceof ld2) {
                                e97Var = ((ld2) ttbVar).getMessageObject();
                            } else {
                                e97Var = null;
                            }
                            if (e97Var != null && ytbVar.q() != null) {
                                ytbVar.H(ytbVar.u, ytbVar.v, e97Var);
                                ytbVar.e(true);
                            }
                        }
                        ytbVar.t();
                    } else if (itemId == 16908320) {
                        ytbVar.C();
                        ytbVar.t();
                    } else if (itemId == 16908322) {
                        ytbVar.G();
                        ytbVar.t();
                    } else {
                        ytbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((bw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, ag6.M0(2131746114, null));
                menu.add(0, 3, 2, ag6.M0(2131743552, null));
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
                ((bw3) this.c).F();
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
        ytb ytbVar;
        ttb ttbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((ytb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((ytb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (ttbVar = (ytbVar = (ytb) this.c).W) != null) {
                    CharSequence r = ytbVar.r(ttbVar, false);
                    if (!((ytb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((ytb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        ytb ytbVar2 = (ytb) this.c;
                        if (!ytbVar2.Z && (ytbVar2.u > 0 || ytbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((ytb) this.c) instanceof ro9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    ytb ytbVar3 = (ytb) this.c;
                    if (ytbVar3 instanceof ro9) {
                        try {
                            xtb xtbVar = ytbVar3.C;
                            if (xtbVar != null) {
                                context = xtbVar.getContext();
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
                ytb ytbVar4 = (ytb) this.c;
                if (ytbVar4.k0 != null && ytbVar4.q() != null) {
                    a0f.b(((ytb) this.c).q().toString(), new ktb(this, menu), new ktb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public yv3(bw3 bw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = bw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
