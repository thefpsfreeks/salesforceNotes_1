import { LightningElement } from 'lwc';

export default class Student360 extends LightningElement {

    openFacebook(){
        window.open('https://www.facebook.com/');
}
    openTwitter(){
        window.open('https://twitter.com/home?lang=en');
    }
}