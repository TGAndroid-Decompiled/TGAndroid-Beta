package org.telegram.ui.ActionBar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class e {
    protected a actionBar;
    protected Bundle arguments;
    private int bottomInset;
    private q21 bulletinDelegate;
    protected boolean finishing;
    protected boolean fragmentBeginToShow;
    public View fragmentView;
    private Runnable fullyVisibleListener;
    protected boolean inBubbleMode;
    protected boolean inMenuMode;
    protected boolean inPreviewMode;
    public boolean isFinished;
    private boolean isFullyVisible;
    private ViewGroup listViewForSimpleGlass;
    protected View navigationBarFadeView;
    protected Dialog parentDialog;
    protected zo5 parentLayout;
    private ah0 previewDelegate;
    private boolean removingFromStack;
    protected hvb resourceProvider;
    public ArrayList<yg0> sheetsStack;
    protected nsa simpleActionBar;
    private dh0 simpleGlass;
    private wsa simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = nic.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final n25 glassEngine = new n25();
    private final hvb themedColors = new od(this, (byte) 1);
    protected nu5 mSystemInsets = nu5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new xg0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        w44 v;
        if (eVar != null) {
            if (!eVar.hasShownFullyVisibleSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownFullyVisibleSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean hasSheets(e eVar) {
        w44 v;
        if (eVar != null) {
            if (!eVar.hasShownSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean X(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(yg0 yg0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        ujb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = yg0Var;
            yg0Var.n(new gc8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(yg0Var);
        updateSheetsVisibility();
    }

    public boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return true;
    }

    public boolean allowPresentFragment() {
        return true;
    }

    public void attachSheets(b bVar) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                yg0 yg0Var = this.sheetsStack.get(i);
                if (yg0Var != null && yg0Var.w()) {
                    pl.D2(yg0Var.d());
                    bVar.addView(yg0Var.d());
                }
            }
        }
    }

    public boolean canBeginSlide() {
        return true;
    }

    public void checkSystemBarColors() {
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ((LaunchActivity) parentActivity).H(true, true, true);
        }
    }

    public void clearSheets() {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<yg0> arrayList2 = this.sheetsStack;
                if (size >= 0) {
                    arrayList2.get(size).a(true);
                    size--;
                } else {
                    arrayList2.clear();
                    return;
                }
            }
        }
    }

    public void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
            this.fragmentView = null;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            pl.D2(nsaVar);
            this.simpleActionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    public boolean clipsScrimUnderOccluders() {
        return false;
    }

    public boolean closeLastFragment() {
        return false;
    }

    public boolean closeOpenMenuOverlay(boolean z) {
        wsa wsaVar = this.simpleMenuOverlay;
        if (wsaVar != null && wsaVar.I) {
            if (z) {
                wsaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    this.sheetsStack.get(size).p();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public a createActionBar(Context context) {
        zo5 zo5Var;
        a aVar = new a(context, getResourceProvider());
        jwb.h(lvb.s8, this.themedColors, aVar);
        jwb.l(aVar, 3, lvb.t8, this.themedColors);
        jwb.a(aVar, lvb.z8, this.themedColors, true);
        jwb.l(aVar, 1, lvb.v8, this.themedColors);
        jwb.b(aVar, lvb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((zo5Var = this.parentLayout) == null || !((ActionBarLayout) zo5Var).T0)) {
            return aVar;
        }
        aVar.setOccupyStatusBar(false);
        return aVar;
    }

    public o createArticleViewer(boolean z) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        if (!z) {
            if ((getLastSheet() instanceof fx) && getLastSheet().s()) {
                return ((fx) getLastSheet()).L;
            }
            zo5 zo5Var = this.parentLayout;
            if ((zo5Var instanceof ActionBarLayout) && ((ActionBarLayout) zo5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof fx)) {
                fx fxVar = (fx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (fxVar.s()) {
                    return fxVar.L;
                }
            }
        }
        o oVar = new o(this);
        fx fxVar2 = oVar.L;
        addSheet(fxVar2);
        ry0.a(fxVar2);
        return oVar;
    }

    public ujb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        ujb ujbVar = new ujb(this);
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).b) {
            ujbVar.r1 = true;
        }
        this.sheetsStack.add(ujbVar);
        updateSheetsVisibility();
        return ujbVar;
    }

    public nsa createSimpleActionBar(Context context) {
        zo5 zo5Var;
        nsa nsaVar = new nsa(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((zo5Var = this.parentLayout) == null || !((ActionBarLayout) zo5Var).T0)) {
            return nsaVar;
        }
        nsaVar.setOccupyStatusBar(false);
        return nsaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                yg0 yg0Var = this.sheetsStack.get(i);
                if (yg0Var != null && yg0Var.w()) {
                    pl.D2(yg0Var.d());
                }
            }
        }
    }

    public void dismissCurrentDialog() {
        Dialog dialog = this.visibleDialog;
        if (dialog == null) {
            return;
        }
        try {
            dialog.dismiss();
            this.visibleDialog = null;
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = pl.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        ah0 ah0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (ah0Var = this.previewDelegate) != null) {
            ((jk3) ((pl9) ah0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null) {
            ((ActionBarLayout) zo5Var).t();
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.currentAccount);
    }

    public a getActionBar() {
        return this.actionBar;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public o getArticleViewer() {
        if ((getLastSheet() instanceof fx) && getLastSheet().s()) {
            return ((fx) getLastSheet()).L;
        }
        zo5 zo5Var = this.parentLayout;
        if ((zo5Var instanceof ActionBarLayout) && ((ActionBarLayout) zo5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof fx)) {
            fx fxVar = (fx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (fxVar.s()) {
                return fxVar.L;
            }
            return null;
        }
        return null;
    }

    public uo5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public dh0 getBaseSimpleGlass() {
        dh0 dh0Var = this.simpleGlass;
        if (dh0Var == null) {
            dh0 dh0Var2 = new dh0(this.glassEngine, new h6(this, (byte) 4));
            this.simpleGlass = dh0Var2;
            return dh0Var2;
        }
        return dh0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public q21 getBulletinDelegate() {
        return this.bulletinDelegate;
    }

    public FrameLayout getBulletinLayoutContainer() {
        return getLayoutContainer();
    }

    public int getClassGuid() {
        return this.classGuid;
    }

    public ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(getAccountInstance().a);
    }

    public ix2 getContactsController() {
        return ix2.r(getAccountInstance().a);
    }

    public Context getContext() {
        return getParentActivity();
    }

    public int getCurrentAccount() {
        return this.currentAccount;
    }

    public Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        return null;
    }

    public os3 getDownloadController() {
        return os3.q(getAccountInstance().a);
    }

    public nv3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return nv3.b;
        }
        return nv3.a;
    }

    public ze4 getFileLoader() {
        return ze4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && zo5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public gz4 getGiftAuctionsController() {
        return gz4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zo5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public yg0 getLastSheet() {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public ujb getLastStoryViewer() {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof ujb) && this.sheetsStack.get(size).s()) {
                    return (ujb) this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public FrameLayout getLayoutContainer() {
        View view = this.fragmentView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                return (FrameLayout) parent;
            }
            return null;
        }
        return null;
    }

    public td9 getListViewForSimpleGlass() {
        return null;
    }

    public uh6 getLocationController() {
        return uh6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public sw6 getMediaDataController() {
        return sw6.d0(getAccountInstance().a);
    }

    public kh7 getMessagesController() {
        return kh7.s1(getAccountInstance().a);
    }

    public ak7 getMessagesStorage() {
        return ak7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int v0 = lvb.v0(lvb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                yg0 yg0Var = this.sheetsStack.get(i);
                if (yg0Var.w()) {
                    v0 = yg0Var.e(v0);
                }
            }
        }
        return v0;
    }

    public rt7 getNotificationCenter() {
        return rt7.f(getAccountInstance().a);
    }

    public qv7 getNotificationsController() {
        return qv7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public ujb getOrCreateStoryViewer(int i) {
        ujb ujbVar;
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        ujb ujbVar2 = null;
        if (!arrayList.isEmpty() && (a10.g(1, this.sheetsStack) instanceof ujb)) {
            ujbVar = (ujb) a10.g(1, this.sheetsStack);
        } else {
            ujbVar = null;
        }
        if (ujbVar != null && ujbVar.h != i) {
            ujbVar.o(true);
            removeSheet(ujbVar);
        } else {
            ujbVar2 = ujbVar;
        }
        if (ujbVar2 == null) {
            ujb ujbVar3 = new ujb(this);
            zo5 zo5Var = this.parentLayout;
            if (zo5Var != null && ((ActionBarLayout) zo5Var).b) {
                ujbVar3.r1 = true;
            }
            this.sheetsStack.add(ujbVar3);
            updateSheetsVisibility();
            return ujbVar3;
        }
        return ujbVar2;
    }

    public Activity getParentActivity() {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null) {
            return zo5Var.getParentActivity();
        }
        return null;
    }

    public zo5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public hvb getResourceProvider() {
        return this.resourceProvider;
    }

    public g5a getScrollViewForSimpleGlass() {
        return null;
    }

    public p4a getSecretChatHelper() {
        return p4a.i(getAccountInstance().a);
    }

    public kea getSendMessagesHelper() {
        return kea.B(getAccountInstance().a);
    }

    public nsa getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public wsa getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            nsa nsaVar = this.simpleActionBar;
            if (nsaVar != null && (nsaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        wsa wsaVar = this.simpleMenuOverlay;
        if (wsaVar == null || wsaVar.getParent() != viewGroup) {
            wsa wsaVar2 = this.simpleMenuOverlay;
            if (wsaVar2 != null) {
                wsaVar2.a(false);
                pl.D2(this.simpleMenuOverlay);
            }
            wsa wsaVar3 = new wsa(viewGroup.getContext());
            this.simpleMenuOverlay = wsaVar3;
            viewGroup.addView(wsaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<lwb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return lvb.v0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return lvb.P0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint paint;
        if (getResourceProvider() != null) {
            paint = getResourceProvider().e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return lvb.T0(str);
    }

    public nic getUserConfig() {
        return nic.h(getAccountInstance().a);
    }

    public Dialog getVisibleDialog() {
        return this.visibleDialog;
    }

    public boolean hasForceLightStatusBar() {
        return false;
    }

    public boolean hasOwnBackground() {
        return this.hasOwnBackground;
    }

    public boolean hasSheet() {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).h()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasShownSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasStoryViewer() {
        if (getLastStoryViewer() != null) {
            return true;
        }
        return false;
    }

    public boolean hideKeyboardOnShow() {
        return true;
    }

    public boolean isActionBarCrossfadeEnabled() {
        if (this.actionBar != null) {
            return true;
        }
        return false;
    }

    public boolean isBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public boolean isBotView(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                this.sheetsStack.get(i);
            }
        }
        return false;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    public boolean isInBubbleMode() {
        return this.inBubbleMode;
    }

    public boolean isInPreviewMode() {
        return this.inPreviewMode;
    }

    public boolean isLastFragment() {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && zo5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int w0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || lvb.B0().o()) {
                hvb resourceProvider = getResourceProvider();
                int i = lvb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    i = lvb.w8;
                } else if (this.simpleActionBar != null) {
                    i = lvb.a7;
                }
                if (resourceProvider != null) {
                    w0 = resourceProvider.g(i);
                } else {
                    w0 = lvb.w0(null, i, true);
                }
                if (mo2.h(w0) <= 0.699999988079071d) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean isPaused() {
        return this.isPaused;
    }

    public boolean isRemovingFromStack() {
        return this.removingFromStack;
    }

    public boolean isStoryViewer(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                yg0 yg0Var = this.sheetsStack.get(i);
                if ((yg0Var instanceof ujb) && view == ((ujb) yg0Var).s) {
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated
    public boolean isSupportEdgeToEdge() {
        return false;
    }

    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void movePreviewFragment(float r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.e.movePreviewFragment(float):void");
    }

    public boolean needDelayOpenAnimation() {
        return false;
    }

    public boolean onBackPressed(boolean z) {
        if (closeOpenMenuOverlay(z)) {
            return false;
        }
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
            }
            return false;
        }
        return true;
    }

    public void onBecomeFullyHidden() {
        this.isFullyVisible = false;
        updateSheetsVisibility();
    }

    public void onBecomeFullyVisible() {
        String title;
        this.isFullyVisible = true;
        if (((AccessibilityManager) org.telegram.messenger.a.b.getSystemService("accessibility")).isEnabled()) {
            a actionBar = getActionBar();
            if (actionBar == null) {
                nsa nsaVar = this.simpleActionBar;
                if (nsaVar != null) {
                    title = nsaVar.getTitle();
                }
            } else {
                title = actionBar.getTitle();
            }
            if (!TextUtils.isEmpty(title)) {
                setParentActivityTitle(title);
            }
        }
        Runnable runnable = this.fullyVisibleListener;
        if (runnable != null) {
            this.fullyVisibleListener = null;
            runnable.run();
        }
        updateSheetsVisibility();
        checkSystemBarColors();
    }

    public void onBeginSlide() {
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing()) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            r6 r6Var = aVar.F;
            if (r6Var != null) {
                int childCount = r6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = r6Var.getChildAt(i);
                    if (childAt instanceof s7) {
                        ((s7) childAt).p();
                    }
                }
            }
        }
    }

    public AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    public boolean onFragmentCreate() {
        return true;
    }

    public void onFragmentDestroy() {
        boolean z;
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.isFinished = true;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setEnabled(false);
        }
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !pl.Q1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (lvb.w0(null, lvb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            pl.m3(parentActivity, z);
        }
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                yg0 yg0Var = this.sheetsStack.get(size);
                yg0Var.b(false);
                yg0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public tad onInsetsInternal(View view, tad tadVar) {
        int i;
        int i2 = 0;
        nu5 I0 = pl.I0(tadVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            nsa nsaVar = this.simpleActionBar;
            if (nsaVar != null && nsaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, pl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            dh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < pl.M(40.0f)) {
                i2 = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i2);
        }
        int i3 = I0.a;
        int i4 = I0.b;
        int i5 = I0.c;
        int i6 = I0.d;
        this.bottomInset = i6;
        onInsets(i3, i4, i5, i6);
        return tad.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            r6 r6Var = aVar.F;
            if (r6Var != null) {
                int childCount = r6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = r6Var.getChildAt(i);
                    if (childAt instanceof s7) {
                        ((s7) childAt).p();
                    }
                }
            }
        }
        wsa wsaVar = this.simpleMenuOverlay;
        if (wsaVar != null) {
            wsaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            ujb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            tjb tjbVar = lastStoryViewer.A0;
            if (tjbVar != null) {
                tjbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!me6.a(lastStoryViewer.B0)) {
                je6 je6Var = lastStoryViewer.E0;
                if (je6Var != null) {
                    je6Var.e(0L, null);
                }
                ie6 ie6Var = lastStoryViewer.B0;
                if (ie6Var != null) {
                    if (ie6Var.n) {
                        ie6Var.d();
                    } else {
                        ie6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            il9 il9Var = lastStoryViewer.u1;
            if (il9Var != null) {
                il9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = true;
            aVar.W();
        }
        if (getLastStoryViewer() != null) {
            ujb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.x() != null) {
                lastStoryViewer.x().e1(false);
            }
            il9 il9Var = lastStoryViewer.u1;
            if (il9Var != null) {
                il9Var.a(false);
            }
            getLastStoryViewer().U();
        }
    }

    public void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.inTransitionAnimation = false;
    }

    public void onTransitionAnimationStart(boolean z, boolean z2) {
        this.inTransitionAnimation = true;
        if (z) {
            this.fragmentBeginToShow = true;
        }
    }

    public void onViewCreated(View view) {
        this.glassEngine.i(view);
    }

    public View performCreateView(Context context) {
        td9 td9Var;
        int i;
        View createView = createView(context);
        td9 listViewForSimpleGlass = getListViewForSimpleGlass();
        g5a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            td9Var = listViewForSimpleGlass;
        } else {
            td9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = td9Var;
        if (td9Var != null && (createView instanceof FrameLayout)) {
            dh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                hvb hvbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new ch0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                n25 n25Var = baseSimpleGlass.a;
                n25Var.getClass();
                scrollViewForSimpleGlass.M.add(new h25(n25Var, scrollViewForSimpleGlass));
                i25 i25Var = new i25(n25Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(i25Var)) {
                    scrollViewForSimpleGlass.K.add(i25Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, hvbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            nsa nsaVar = this.simpleActionBar;
            if (nsaVar != null && nsaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, pl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            dh0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = j0f.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        zo5 zo5Var;
        if (allowPresentFragment() && (zo5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zo5Var;
            actionBarLayout.getClass();
            wo5 wo5Var = new wo5(eVar);
            wo5Var.b = z;
            wo5Var.c = z2;
            wo5Var.d = true;
            wo5Var.e = false;
            wo5Var.f = null;
            if (actionBarLayout.R(wo5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        zo5 zo5Var;
        if (allowPresentFragment() && (zo5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zo5Var;
            actionBarLayout.getClass();
            wo5 wo5Var = new wo5(eVar);
            wo5Var.e = true;
            if (actionBarLayout.R(wo5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        zo5 zo5Var;
        if (allowPresentFragment() && (zo5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zo5Var;
            actionBarLayout.getClass();
            wo5 wo5Var = new wo5(eVar);
            wo5Var.e = true;
            wo5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(wo5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        zo5 zo5Var;
        if (!this.isFinished && (zo5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) zo5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(yg0 yg0Var) {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(yg0Var);
        updateSheetsVisibility();
    }

    public void resetFragment() {
        if (this.isFinished) {
            clearViews();
            this.isFinished = false;
            this.finishing = false;
        }
    }

    public void resumeDelayedFragmentAnimation() {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) zo5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                pl.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(q21 q21Var) {
        this.bulletinDelegate = q21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            xob.c("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null) {
            zo5Var.setFragmentPanTranslationOffset(i);
        }
    }

    public void setFragmentView(View view) {
        this.fragmentView = view;
    }

    public void setHasOwnBackground(boolean z) {
        this.hasOwnBackground = z;
    }

    public void setInBubbleMode(boolean z) {
        this.inBubbleMode = z;
    }

    public void setInMenuMode(boolean z) {
        this.inMenuMode = z;
    }

    public void setInPreviewMode(boolean z) {
        this.inPreviewMode = z;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setOccupyStatusBar(!z);
        }
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                yg0 yg0Var = this.sheetsStack.get(i2);
                if (yg0Var != null) {
                    yg0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        boolean z;
        if (!isSupportEdgeToEdge()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity instanceof LaunchActivity) {
                ((LaunchActivity) parentActivity).D0(i);
            } else if (parentActivity != null) {
                Window window = parentActivity.getWindow();
                if (Build.VERSION.SDK_INT >= 26 && window != null) {
                    window.getNavigationBarColor();
                }
            }
            if (pl.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            pl.j3(parentActivity, z);
            zo5 zo5Var = this.parentLayout;
            if (zo5Var != null) {
                zo5Var.setNavigationBarColor(i);
            }
        }
    }

    public void setParentActivityTitle(CharSequence charSequence) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            parentActivity.setTitle(charSequence);
        }
    }

    public void setParentFragment(e eVar) {
        setParentLayout(eVar.parentLayout);
        this.fragmentView = createView(this.parentLayout.getView().getContext());
    }

    public void setParentGlass(RectF rectF, Runnable runnable) {
        if (this.simpleGlass != null) {
            n25 n25Var = this.glassEngine;
            RectF rectF2 = n25Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    n25Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                n25Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(zo5 zo5Var) {
        boolean z;
        zo5 zo5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != zo5Var) {
            this.parentLayout = zo5Var;
            if (zo5Var != null && ((ActionBarLayout) zo5Var).f) {
                z = true;
            } else {
                z = false;
            }
            this.inBubbleMode = z;
            View view = this.fragmentView;
            if (view != null) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                if (viewGroup2 != null) {
                    try {
                        onRemoveFromParent();
                        viewGroup2.removeViewInLayout(this.fragmentView);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                zo5 zo5Var3 = this.parentLayout;
                if (zo5Var3 != null && zo5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                zo5 zo5Var4 = this.parentLayout;
                if (zo5Var4 != null && zo5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (zo5Var2 = this.parentLayout) != null && zo5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                pl.D2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    nsa createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new wg0(this, (byte) 0));
                    return;
                }
                return;
            }
            zo5 zo5Var5 = this.parentLayout;
            if (zo5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(zo5Var5.getView().getContext());
                this.actionBar = createActionBar;
                if (createActionBar != null) {
                    createActionBar.u0 = this;
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.isPaused == z) {
            return;
        }
        if (z) {
            onPause();
        } else {
            onResume();
        }
    }

    public void setPreviewDelegate(ah0 ah0Var) {
        this.previewDelegate = ah0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(hvb hvbVar) {
        this.resourceProvider = hvbVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.S(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null && aVar.L) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(u31 u31Var) {
        float f;
        y21 y21Var = u31Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && y21Var != null && y21Var.canHaveGlassBackground()) {
            final hm0 c = this.simpleGlass.c.c(y21Var, null, false);
            c.q(x1e.c(getResourceProvider()));
            if (u31Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(pl.M(f));
            y21Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    n25 n25Var = e.this.glassEngine;
                    ArrayList arrayList = n25Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((m25) arrayList.get(size)).b == c && ((m25) arrayList.remove(size)).i) {
                            n25Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public zo5[] showAsSheet(e eVar, zg0 zg0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        zo5[] zo5VarArr = {new to5(getParentActivity(), new m0(r7, (byte) 29))};
        zo5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(zo5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), zg0Var, zo5VarArr, eVar, r7);
        ly0[] ly0VarArr = {dVar};
        if (zg0Var != null) {
            dVar.n0(false);
            ly0VarArr[0].T0 = zg0Var.a;
        }
        ly0 ly0Var = ly0VarArr[0];
        eVar.parentDialog = ly0Var;
        ly0Var.Q0 = true;
        ly0Var.show();
        return zo5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        zo5 zo5Var;
        if (dialog != null && (zo5Var = this.parentLayout) != null && !((ActionBarLayout) zo5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<yg0> arrayList = this.sheetsStack;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).t(dialog)) {
                            return dialog;
                        }
                    }
                }
                try {
                    Dialog dialog2 = this.visibleDialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                        this.visibleDialog = null;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new pf(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && (activity = (actionBarLayout = (ActionBarLayout) zo5Var).R0) != null) {
            if (actionBarLayout.a0) {
                AnimatorSet animatorSet = actionBarLayout.L;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.L = null;
                }
                if (actionBarLayout.F0 != null) {
                    actionBarLayout.I();
                } else if (actionBarLayout.G0 != null) {
                    actionBarLayout.L();
                }
                actionBarLayout.s.invalidate();
            }
            if (intent != null) {
                activity.startActivityForResult(intent, i);
            }
        }
    }

    public void updateSheetsVisibility() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                yg0 yg0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                yg0Var.b(z);
            }
        }
    }

    public boolean useFadeDrawableForActionBar() {
        return true;
    }

    public boolean useSimpleActionBar() {
        return false;
    }

    public void whenFullyVisible(Runnable runnable) {
        this.fullyVisibleListener = runnable;
    }

    public void removeSelfFromStack() {
        removeSelfFromStack(false);
    }

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onBottomSheetCreated() {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        zo5 zo5Var;
        if (this.isFinished || (zo5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) zo5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        zo5 zo5Var;
        return allowPresentFragment() && (zo5Var = this.parentLayout) != null && ((ActionBarLayout) zo5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        zo5 zo5Var;
        return allowPresentFragment() && (zo5Var = this.parentLayout) != null && ((ActionBarLayout) zo5Var).S(eVar);
    }

    public boolean presentFragment(wo5 wo5Var) {
        zo5 zo5Var;
        return allowPresentFragment() && (zo5Var = this.parentLayout) != null && ((ActionBarLayout) zo5Var).R(wo5Var);
    }

    public void onSlideProgress(boolean z, float f) {
    }

    public void onTransitionAnimationProgress(boolean z, float f) {
    }

    public void prepareFragmentToSlide(boolean z, boolean z2) {
    }

    public void onActivityResultFragment(int i, int i2, Intent intent) {
    }

    public void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
    }

    public ujb getOrCreateStoryViewer() {
        ArrayList<yg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        ujb ujbVar = (arrayList.isEmpty() || !(a10.g(1, this.sheetsStack) instanceof ujb)) ? null : (ujb) a10.g(1, this.sheetsStack);
        if (ujbVar == null) {
            ujbVar = new ujb(this);
            zo5 zo5Var = this.parentLayout;
            if (zo5Var != null && ((ActionBarLayout) zo5Var).b) {
                ujbVar.r1 = true;
            }
            this.sheetsStack.add(ujbVar);
            updateSheetsVisibility();
        }
        return ujbVar;
    }

    public zo5[] showAsSheet(e eVar) {
        return showAsSheet(eVar, null);
    }

    public Dialog showDialog(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        return showDialog(dialog, false, onDismissListener);
    }

    public Dialog showDialog(Dialog dialog) {
        return showDialog(dialog, false, null);
    }

    public void onInsets(int i, int i2, int i3, int i4) {
    }
}
