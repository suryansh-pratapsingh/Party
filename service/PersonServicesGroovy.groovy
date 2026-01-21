import org.moqui.context.ExecutionContext

ExecutionContext ec = context.ec

def party = ec.entity.find("party.Party").condition("partyId",partyId).one()

if(party==null){
    ec.message(" Please enter your partyId ")
    return
}

if(party.partyTypeEnumId!="PERSON"){
    ec.message(" your partyid - ${partyId} does not have partyTypeEnumId == PERSON ")
    return
}

ec.entity.makeValue("party.Person").setAll(context).create()

context.responsedata ="Person ${firstName} ${lastName} created successfully!"