package defpackage;
public abstract class z49 extends ib1 implements c46 {
    public final boolean a;

    public z49(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z49.<init>(java.lang.Object, java.lang.Class, java.lang.String, java.lang.String, int):void");
    }

    @Override
    public final c46 getReflected() {
        if (!this.a) {
            z36 compute = compute();
            if (compute != this) {
                return (c46) compute;
            }
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        qwf.c("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    @Override
    public final z36 compute() {
        if (this.a) {
            return this;
        }
        return super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z49) {
            z49 z49Var = (z49) obj;
            if (getOwner().equals(z49Var.getOwner()) && getName().equals(z49Var.getName()) && getSignature().equals(z49Var.getSignature()) && uy5.a(getBoundReceiver(), z49Var.getBoundReceiver())) {
                return true;
            }
            return false;
        } else if (!(obj instanceof c46)) {
            return false;
        } else {
            return obj.equals(compute());
        }
    }

    public final int hashCode() {
        int hashCode = getName().hashCode();
        return getSignature().hashCode() + ((hashCode + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        z36 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
