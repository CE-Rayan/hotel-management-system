package phase_2;

public class node {
private room dataRo;
private node nextRo;
private reservation dataRe;
private node nextRe;
private customer dataC;
private node nextC;
private person dataP;
private node nextP;


public customer getDataC() {
	return dataC;
}
public void setDataC(customer dataC) {
	this.dataC = dataC;
}
public node getNextC() {
	return nextC;
}
public void setNextC(node nextC) {
	this.nextC = nextC;
}
public person getDataP() {
	return dataP;
}
public void setDataP(person dataP) {
	this.dataP = dataP;
}
public node getNextP() {
	return nextP;
}
public void setNextP(node nextP) {
	this.nextP = nextP;
}
public node(room r) {dataRo = r ; nextRo = null ; }
public room getDataRo() {
	return dataRo;
}

public void setDataRo(room dataRo) {
	this.dataRo = dataRo;
}
public node getNextRo() {
	return nextRo;
}
public void setNextRo(node nextRo) {
	this.nextRo = nextRo;
}

public  node(reservation r) {
	dataRe = r;
	nextRe = null;
}
public reservation getDataRe() {
	return dataRe;
}
public void setDataRe(reservation dataRe) {
	this.dataRe = dataRe;
}
public node getNextRe() {
	return nextRe;
}
public void setNextRe(node nextRe) {
	this.nextRe = nextRe;
}


public node(person p) {
	dataP=p;
	nextP=null;
}

}
