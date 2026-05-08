package oop.classDetail;

// perbandingnan antara menggunakan final method dan tidak
class SocialMedia {

    // method tanpa final
    void facebook() {
        System.out.println("This is facebook socia");
    }

    // method dengan final
    final void instagram() {
        System.out.println("This is Instagran social media");
    }
}

class SocialMediaInfo extends SocialMedia {

    boolean isLogin = false;

    // method masih bisa di override
    @Override
    public void facebook() {
        if (isLogin) {
            System.out.println("facebook login");
        } else {
            System.out.println("facebook logout");
        }
    }

    // override final method maka akan error
    // @Override
    // public void instagram(){
    //       if (isLogin) {
    //         System.out.println("instagram login");
    //     } else {
    //         System.out.println("instagram logout");
    //     }
    // }
}
